package br.com.cinema.controller;

import br.com.cinema.model.Caixa;
import br.com.cinema.util.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class CaixaController {

    public Caixa create(Caixa caixa) {
        if (caixa.getTipo() == null || (!caixa.getTipo().equals("ENTRADA") && !caixa.getTipo().equals("SAIDA"))) {
            throw new IllegalArgumentException("Tipo deve ser ENTRADA ou SAIDA");
        }
        if (caixa.getValor() == null || caixa.getValor().compareTo(java.math.BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Valor deve ser maior que zero");
        }
        if (caixa.getOrigem() == null || (!caixa.getOrigem().equals("INGRESSO") && !caixa.getOrigem().equals("PRODUTO") && !caixa.getOrigem().equals("AJUSTE"))) {
            throw new IllegalArgumentException("Origem deve ser INGRESSO, PRODUTO ou AJUSTE");
        }
        if (caixa.getDataMov() == null) {
            caixa.setDataMov(java.time.LocalDateTime.now());
        }

        String sql = "INSERT INTO caixa (tipo, descricao, valor, data_mov, origem) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, caixa.getTipo());
            stmt.setString(2, caixa.getDescricao());
            stmt.setBigDecimal(3, caixa.getValor());
            stmt.setTimestamp(4, Timestamp.valueOf(caixa.getDataMov()));
            stmt.setString(5, caixa.getOrigem());

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    caixa.setIdMov(rs.getInt(1));
                }
            }

            return caixa;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao criar movimentação: " + e.getMessage(), e);
        }
    }

    public Caixa read(Integer id) {
        String sql = "SELECT * FROM caixa WHERE id_mov = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToCaixa(rs);
                }
            }

            return null;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao buscar movimentação: " + e.getMessage(), e);
        }
    }

    public List<Caixa> listAll() {
        String sql = "SELECT * FROM caixa ORDER BY id_mov";
        List<Caixa> movimentacoes = new ArrayList<>();

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                movimentacoes.add(mapResultSetToCaixa(rs));
            }

            return movimentacoes;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao listar movimentações: " + e.getMessage(), e);
        }
    }

    public Caixa update(Caixa caixa) {
        if (caixa.getIdMov() == null) {
            throw new IllegalArgumentException("ID é obrigatório para atualização");
        }
        if (caixa.getTipo() == null || (!caixa.getTipo().equals("ENTRADA") && !caixa.getTipo().equals("SAIDA"))) {
            throw new IllegalArgumentException("Tipo deve ser ENTRADA ou SAIDA");
        }
        if (caixa.getValor() == null || caixa.getValor().compareTo(java.math.BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Valor deve ser maior que zero");
        }
        if (caixa.getOrigem() == null || (!caixa.getOrigem().equals("INGRESSO") && !caixa.getOrigem().equals("PRODUTO") && !caixa.getOrigem().equals("AJUSTE"))) {
            throw new IllegalArgumentException("Origem deve ser INGRESSO, PRODUTO ou AJUSTE");
        }

        String sql = "UPDATE caixa SET tipo = ?, descricao = ?, valor = ?, data_mov = ?, origem = ? WHERE id_mov = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, caixa.getTipo());
            stmt.setString(2, caixa.getDescricao());
            stmt.setBigDecimal(3, caixa.getValor());
            stmt.setTimestamp(4, Timestamp.valueOf(caixa.getDataMov()));
            stmt.setString(5, caixa.getOrigem());
            stmt.setInt(6, caixa.getIdMov());

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new IllegalArgumentException("Movimentação não encontrada");
            }

            return caixa;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao atualizar movimentação: " + e.getMessage(), e);
        }
    }

    public boolean delete(Integer id) {
        String sql = "DELETE FROM caixa WHERE id_mov = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao deletar movimentação: " + e.getMessage(), e);
        }
    }

    private Caixa mapResultSetToCaixa(ResultSet rs) throws Exception {
        Caixa caixa = new Caixa();
        caixa.setIdMov(rs.getInt("id_mov"));
        caixa.setTipo(rs.getString("tipo"));
        caixa.setDescricao(rs.getString("descricao"));
        caixa.setValor(rs.getBigDecimal("valor"));
        Timestamp dataMov = rs.getTimestamp("data_mov");
        if (dataMov != null) {
            caixa.setDataMov(dataMov.toLocalDateTime());
        }
        caixa.setOrigem(rs.getString("origem"));
        return caixa;
    }
}
