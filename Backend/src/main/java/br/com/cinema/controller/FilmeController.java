package br.com.cinema.controller;

import br.com.cinema.model.Filme;
import br.com.cinema.util.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class FilmeController {

    public Filme create(Filme filme) {
        if (filme.getTitulo() == null || filme.getTitulo().trim().isEmpty()) {
            throw new IllegalArgumentException("Título é obrigatório");
        }
        if (filme.getDuracaoMin() == null || filme.getDuracaoMin() <= 0) {
            throw new IllegalArgumentException("Duração deve ser maior que zero");
        }

        String sql = "INSERT INTO filmes (titulo, genero, duracao_min, classificacao, sinopse, data_estreia) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, filme.getTitulo());
            stmt.setString(2, filme.getGenero());
            stmt.setInt(3, filme.getDuracaoMin());
            stmt.setString(4, filme.getClassificacao());
            stmt.setString(5, filme.getSinopse());
            if (filme.getDataEstreia() != null) {
                stmt.setDate(6, java.sql.Date.valueOf(filme.getDataEstreia()));
            } else {
                stmt.setDate(6, null);
            }

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    filme.setIdFilme(rs.getInt(1));
                }
            }

            return filme;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao criar filme: " + e.getMessage(), e);
        }
    }

    public Filme read(Integer id) {
        String sql = "SELECT * FROM filmes WHERE id_filme = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToFilme(rs);
                }
            }

            return null;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao buscar filme: " + e.getMessage(), e);
        }
    }

    public List<Filme> listAll() {
        String sql = "SELECT * FROM filmes ORDER BY id_filme";
        List<Filme> filmes = new ArrayList<>();

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                filmes.add(mapResultSetToFilme(rs));
            }

            return filmes;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao listar filmes: " + e.getMessage(), e);
        }
    }

    public Filme update(Filme filme) {
        if (filme.getIdFilme() == null) {
            throw new IllegalArgumentException("ID é obrigatório para atualização");
        }
        if (filme.getTitulo() == null || filme.getTitulo().trim().isEmpty()) {
            throw new IllegalArgumentException("Título é obrigatório");
        }
        if (filme.getDuracaoMin() == null || filme.getDuracaoMin() <= 0) {
            throw new IllegalArgumentException("Duração deve ser maior que zero");
        }

        String sql = "UPDATE filmes SET titulo = ?, genero = ?, duracao_min = ?, classificacao = ?, sinopse = ?, data_estreia = ? WHERE id_filme = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, filme.getTitulo());
            stmt.setString(2, filme.getGenero());
            stmt.setInt(3, filme.getDuracaoMin());
            stmt.setString(4, filme.getClassificacao());
            stmt.setString(5, filme.getSinopse());
            if (filme.getDataEstreia() != null) {
                stmt.setDate(6, java.sql.Date.valueOf(filme.getDataEstreia()));
            } else {
                stmt.setDate(6, null);
            }
            stmt.setInt(7, filme.getIdFilme());

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new IllegalArgumentException("Filme não encontrado");
            }

            return filme;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao atualizar filme: " + e.getMessage(), e);
        }
    }

    public boolean delete(Integer id) {
        // Primeiro verifica se há sessões relacionadas
        if (hasSessoesRelacionadas(id)) {
            throw new RuntimeException("Não é possível excluir este filme pois existem sessões associadas a ele. " +
                    "Delete as sessões primeiro ou use deleteCascade() para excluir tudo.");
        }

        String sql = "DELETE FROM filmes WHERE id_filme = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao deletar filme: " + e.getMessage(), e);
        }
    }

    public boolean deleteCascade(Integer id) {
        String sqlDeleteSessoes = "DELETE FROM sessoes WHERE id_filme = ?";
        String sqlDeleteFilme = "DELETE FROM filmes WHERE id_filme = ?";

        try (Connection conn = Conexao.getConnection()) {
            conn.setAutoCommit(false);

            try {
                // Primeiro deleta as sessões relacionadas
                try (PreparedStatement stmtSessoes = conn.prepareStatement(sqlDeleteSessoes)) {
                    stmtSessoes.setInt(1, id);
                    stmtSessoes.executeUpdate();
                }

                // Depois deleta o filme
                try (PreparedStatement stmtFilme = conn.prepareStatement(sqlDeleteFilme)) {
                    stmtFilme.setInt(1, id);
                    int rowsAffected = stmtFilme.executeUpdate();

                    if (rowsAffected > 0) {
                        conn.commit();
                        return true;
                    } else {
                        conn.rollback();
                        return false;
                    }
                }
            } catch (Exception e) {
                conn.rollback();
                throw e;
            }
        } catch (Exception e) {
            throw new RuntimeException("Erro ao deletar filme em cascata: " + e.getMessage(), e);
        }
    }

    public boolean hasSessoesRelacionadas(Integer idFilme) {
        String sql = "SELECT COUNT(*) FROM sessoes WHERE id_filme = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idFilme);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }

            return false;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao verificar sessões relacionadas: " + e.getMessage(), e);
        }
    }

    public int countSessoesRelacionadas(Integer idFilme) {
        String sql = "SELECT COUNT(*) FROM sessoes WHERE id_filme = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idFilme);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }

            return 0;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao contar sessões relacionadas: " + e.getMessage(), e);
        }
    }

    private Filme mapResultSetToFilme(ResultSet rs) throws Exception {
        Filme filme = new Filme();
        filme.setIdFilme(rs.getInt("id_filme"));
        filme.setTitulo(rs.getString("titulo"));
        filme.setGenero(rs.getString("genero"));
        filme.setDuracaoMin(rs.getInt("duracao_min"));
        filme.setClassificacao(rs.getString("classificacao"));
        filme.setSinopse(rs.getString("sinopse"));
        java.sql.Date dataEstreia = rs.getDate("data_estreia");
        if (dataEstreia != null) {
            filme.setDataEstreia(dataEstreia.toLocalDate());
        }
        return filme;
    }
}
