package br.com.cinema.controller;

import br.com.cinema.model.VendaProduto;
import br.com.cinema.util.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class VendaProdutoController {

    public VendaProduto create(VendaProduto venda) {
        if (venda.getValorTotal() == null || venda.getValorTotal().compareTo(java.math.BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Valor total deve ser maior que zero");
        }
        if (venda.getDataVenda() == null) {
            venda.setDataVenda(java.time.LocalDateTime.now());
        }

        String sql = "INSERT INTO vendas_produtos (data_venda, valor_total) VALUES (?, ?)";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setTimestamp(1, Timestamp.valueOf(venda.getDataVenda()));
            stmt.setBigDecimal(2, venda.getValorTotal());

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    venda.setIdVenda(rs.getInt(1));
                }
            }

            return venda;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao criar venda: " + e.getMessage(), e);
        }
    }

    public VendaProduto read(Integer id) {
        String sql = "SELECT * FROM vendas_produtos WHERE id_venda = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToVendaProduto(rs);
                }
            }

            return null;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao buscar venda: " + e.getMessage(), e);
        }
    }

    public List<VendaProduto> listAll() {
        String sql = "SELECT * FROM vendas_produtos ORDER BY id_venda";
        List<VendaProduto> vendas = new ArrayList<>();

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                vendas.add(mapResultSetToVendaProduto(rs));
            }

            return vendas;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao listar vendas: " + e.getMessage(), e);
        }
    }

    public VendaProduto update(VendaProduto venda) {
        if (venda.getIdVenda() == null) {
            throw new IllegalArgumentException("ID é obrigatório para atualização");
        }
        if (venda.getValorTotal() == null || venda.getValorTotal().compareTo(java.math.BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Valor total deve ser maior que zero");
        }

        String sql = "UPDATE vendas_produtos SET data_venda = ?, valor_total = ? WHERE id_venda = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setTimestamp(1, Timestamp.valueOf(venda.getDataVenda()));
            stmt.setBigDecimal(2, venda.getValorTotal());
            stmt.setInt(3, venda.getIdVenda());

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new IllegalArgumentException("Venda não encontrada");
            }

            return venda;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao atualizar venda: " + e.getMessage(), e);
        }
    }

    public boolean delete(Integer id) {
        String sql = "DELETE FROM vendas_produtos WHERE id_venda = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao deletar venda: " + e.getMessage(), e);
        }
    }

    private VendaProduto mapResultSetToVendaProduto(ResultSet rs) throws Exception {
        VendaProduto venda = new VendaProduto();
        venda.setIdVenda(rs.getInt("id_venda"));
        Timestamp dataVenda = rs.getTimestamp("data_venda");
        if (dataVenda != null) {
            venda.setDataVenda(dataVenda.toLocalDateTime());
        }
        venda.setValorTotal(rs.getBigDecimal("valor_total"));
        return venda;
    }
}
