package br.com.cinema.controller;

import br.com.cinema.model.Sala;
import br.com.cinema.util.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class SalaController {

    public Sala create(Sala sala) {
        if (sala.getNomeSala() == null || sala.getNomeSala().trim().isEmpty()) {
            throw new IllegalArgumentException("Nome da sala é obrigatório");
        }
        if (sala.getCapacidade() == null || sala.getCapacidade() <= 0) {
            throw new IllegalArgumentException("Capacidade deve ser maior que zero");
        }

        String sql = "INSERT INTO salas (nome_sala, capacidade, tipo) VALUES (?, ?, ?)";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, sala.getNomeSala());
            stmt.setInt(2, sala.getCapacidade());
            stmt.setString(3, sala.getTipo());

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    sala.setIdSala(rs.getInt(1));
                }
            }

            return sala;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao criar sala: " + e.getMessage(), e);
        }
    }

    public Sala read(Integer id) {
        String sql = "SELECT * FROM salas WHERE id_sala = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToSala(rs);
                }
            }

            return null;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao buscar sala: " + e.getMessage(), e);
        }
    }

    public List<Sala> listAll() {
        String sql = "SELECT * FROM salas ORDER BY id_sala";
        List<Sala> salas = new ArrayList<>();

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                salas.add(mapResultSetToSala(rs));
            }

            return salas;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao listar salas: " + e.getMessage(), e);
        }
    }

    public Sala update(Sala sala) {
        if (sala.getIdSala() == null) {
            throw new IllegalArgumentException("ID é obrigatório para atualização");
        }
        if (sala.getNomeSala() == null || sala.getNomeSala().trim().isEmpty()) {
            throw new IllegalArgumentException("Nome da sala é obrigatório");
        }
        if (sala.getCapacidade() == null || sala.getCapacidade() <= 0) {
            throw new IllegalArgumentException("Capacidade deve ser maior que zero");
        }

        String sql = "UPDATE salas SET nome_sala = ?, capacidade = ?, tipo = ? WHERE id_sala = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, sala.getNomeSala());
            stmt.setInt(2, sala.getCapacidade());
            stmt.setString(3, sala.getTipo());
            stmt.setInt(4, sala.getIdSala());

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new IllegalArgumentException("Sala não encontrada");
            }

            return sala;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao atualizar sala: " + e.getMessage(), e);
        }
    }

    public boolean delete(Integer id) {
        String sql = "DELETE FROM salas WHERE id_sala = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao deletar sala: " + e.getMessage(), e);
        }
    }

    private Sala mapResultSetToSala(ResultSet rs) throws Exception {
        Sala sala = new Sala();
        sala.setIdSala(rs.getInt("id_sala"));
        sala.setNomeSala(rs.getString("nome_sala"));
        sala.setCapacidade(rs.getInt("capacidade"));
        sala.setTipo(rs.getString("tipo"));
        return sala;
    }
}
