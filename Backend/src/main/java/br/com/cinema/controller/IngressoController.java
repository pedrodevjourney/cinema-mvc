package br.com.cinema.controller;

import br.com.cinema.model.Ingresso;
import br.com.cinema.util.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class IngressoController {

    public Ingresso create(Ingresso ingresso) {
        if (ingresso.getIdSessao() == null) {
            throw new IllegalArgumentException("ID da sessão é obrigatório");
        }
        if (ingresso.getValorPago() == null || ingresso.getValorPago().compareTo(java.math.BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Valor pago deve ser maior que zero");
        }
        if (ingresso.getDataVenda() == null) {
            ingresso.setDataVenda(java.time.LocalDateTime.now());
        }

        String sql = "INSERT INTO ingressos (id_sessao, assento, valor_pago, data_venda) VALUES (?, ?, ?, ?)";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, ingresso.getIdSessao());
            stmt.setString(2, ingresso.getAssento());
            stmt.setBigDecimal(3, ingresso.getValorPago());
            stmt.setTimestamp(4, Timestamp.valueOf(ingresso.getDataVenda()));

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    ingresso.setIdIngresso(rs.getInt(1));
                }
            }

            return ingresso;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao criar ingresso: " + e.getMessage(), e);
        }
    }

    public Ingresso read(Integer id) {
        String sql = "SELECT * FROM ingressos WHERE id_ingresso = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToIngresso(rs);
                }
            }

            return null;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao buscar ingresso: " + e.getMessage(), e);
        }
    }

    public List<Ingresso> listAll() {
        String sql = "SELECT * FROM ingressos ORDER BY id_ingresso";
        List<Ingresso> ingressos = new ArrayList<>();

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                ingressos.add(mapResultSetToIngresso(rs));
            }

            return ingressos;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao listar ingressos: " + e.getMessage(), e);
        }
    }

    public Ingresso update(Ingresso ingresso) {
        if (ingresso.getIdIngresso() == null) {
            throw new IllegalArgumentException("ID é obrigatório para atualização");
        }
        if (ingresso.getIdSessao() == null) {
            throw new IllegalArgumentException("ID da sessão é obrigatório");
        }
        if (ingresso.getValorPago() == null || ingresso.getValorPago().compareTo(java.math.BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Valor pago deve ser maior que zero");
        }

        String sql = "UPDATE ingressos SET id_sessao = ?, assento = ?, valor_pago = ?, data_venda = ? WHERE id_ingresso = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, ingresso.getIdSessao());
            stmt.setString(2, ingresso.getAssento());
            stmt.setBigDecimal(3, ingresso.getValorPago());
            stmt.setTimestamp(4, Timestamp.valueOf(ingresso.getDataVenda()));
            stmt.setInt(5, ingresso.getIdIngresso());

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new IllegalArgumentException("Ingresso não encontrado");
            }

            return ingresso;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao atualizar ingresso: " + e.getMessage(), e);
        }
    }

    public boolean delete(Integer id) {
        String sql = "DELETE FROM ingressos WHERE id_ingresso = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao deletar ingresso: " + e.getMessage(), e);
        }
    }

    private Ingresso mapResultSetToIngresso(ResultSet rs) throws Exception {
        Ingresso ingresso = new Ingresso();
        ingresso.setIdIngresso(rs.getInt("id_ingresso"));
        ingresso.setIdSessao(rs.getInt("id_sessao"));
        ingresso.setAssento(rs.getString("assento"));
        ingresso.setValorPago(rs.getBigDecimal("valor_pago"));
        Timestamp dataVenda = rs.getTimestamp("data_venda");
        if (dataVenda != null) {
            ingresso.setDataVenda(dataVenda.toLocalDateTime());
        }
        return ingresso;
    }
}
