package br.com.cinema.controller;

import br.com.cinema.model.Sessao;
import br.com.cinema.util.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class SessaoController {

    public Sessao create(Sessao sessao) {
        if (sessao.getIdFilme() == null) {
            throw new IllegalArgumentException("ID do filme é obrigatório");
        }
        if (sessao.getIdSala() == null) {
            throw new IllegalArgumentException("ID da sala é obrigatório");
        }
        if (sessao.getHorario() == null) {
            throw new IllegalArgumentException("Horário é obrigatório");
        }
        if (sessao.getValorIngresso() == null || sessao.getValorIngresso().compareTo(java.math.BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Valor do ingresso deve ser maior que zero");
        }

        String sql = "INSERT INTO sessoes (id_filme, id_sala, horario, valor_ingresso) VALUES (?, ?, ?, ?)";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, sessao.getIdFilme());
            stmt.setInt(2, sessao.getIdSala());
            stmt.setTimestamp(3, Timestamp.valueOf(sessao.getHorario()));
            stmt.setBigDecimal(4, sessao.getValorIngresso());

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    sessao.setIdSessao(rs.getInt(1));
                }
            }

            return sessao;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao criar sessão: " + e.getMessage(), e);
        }
    }

    public Sessao read(Integer id) {
        String sql = "SELECT * FROM sessoes WHERE id_sessao = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToSessao(rs);
                }
            }

            return null;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao buscar sessão: " + e.getMessage(), e);
        }
    }

    public List<Sessao> listAll() {
        String sql = "SELECT * FROM sessoes ORDER BY id_sessao";
        List<Sessao> sessoes = new ArrayList<>();

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                sessoes.add(mapResultSetToSessao(rs));
            }

            return sessoes;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao listar sessões: " + e.getMessage(), e);
        }
    }

    public Sessao update(Sessao sessao) {
        if (sessao.getIdSessao() == null) {
            throw new IllegalArgumentException("ID é obrigatório para atualização");
        }
        if (sessao.getIdFilme() == null) {
            throw new IllegalArgumentException("ID do filme é obrigatório");
        }
        if (sessao.getIdSala() == null) {
            throw new IllegalArgumentException("ID da sala é obrigatório");
        }
        if (sessao.getHorario() == null) {
            throw new IllegalArgumentException("Horário é obrigatório");
        }
        if (sessao.getValorIngresso() == null || sessao.getValorIngresso().compareTo(java.math.BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Valor do ingresso deve ser maior que zero");
        }

        String sql = "UPDATE sessoes SET id_filme = ?, id_sala = ?, horario = ?, valor_ingresso = ? WHERE id_sessao = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, sessao.getIdFilme());
            stmt.setInt(2, sessao.getIdSala());
            stmt.setTimestamp(3, Timestamp.valueOf(sessao.getHorario()));
            stmt.setBigDecimal(4, sessao.getValorIngresso());
            stmt.setInt(5, sessao.getIdSessao());

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new IllegalArgumentException("Sessão não encontrada");
            }

            return sessao;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao atualizar sessão: " + e.getMessage(), e);
        }
    }

    public boolean delete(Integer id) {
        String sql = "DELETE FROM sessoes WHERE id_sessao = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao deletar sessão: " + e.getMessage(), e);
        }
    }

    private Sessao mapResultSetToSessao(ResultSet rs) throws Exception {
        Sessao sessao = new Sessao();
        sessao.setIdSessao(rs.getInt("id_sessao"));
        sessao.setIdFilme(rs.getInt("id_filme"));
        sessao.setIdSala(rs.getInt("id_sala"));
        Timestamp horario = rs.getTimestamp("horario");
        if (horario != null) {
            sessao.setHorario(horario.toLocalDateTime());
        }
        sessao.setValorIngresso(rs.getBigDecimal("valor_ingresso"));
        return sessao;
    }
}
