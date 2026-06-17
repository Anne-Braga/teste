package com.twilight.twilight_system.DAO;

import com.twilight.twilight_system.Model.Livro;
import com.twilight.twilight_system.util.ConexaoBanco;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LivroDAO {

    private Connection conectar() throws SQLException {
        return ConexaoBanco.conectar();
    }

    public void salvar(Livro livro) {
        // Tabela 'livro' (singular, conforme sua imagem do banco)
        String sql = "INSERT INTO livro (titulo, autor, genero) VALUES (?, ?, ?)";

        try (Connection conn = conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, livro.getTitulo());
            stmt.setString(2, livro.getAutor());
            stmt.setString(3, livro.getGenero());
            stmt.executeUpdate();
            System.out.println("Livro salvo com sucesso!");
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Erro ao salvar no banco: " + e.getMessage());
        }
    }

    public List<Livro> listarTodos() {
        List<Livro> livros = new ArrayList<>();
        // Tabela 'livro' (singular)
        String sql = "SELECT * FROM livro";

        try (Connection conn = conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Livro l = new Livro(
                        rs.getString("titulo"),
                        rs.getString("autor"),
                        rs.getString("genero")
                );
                l.setId(rs.getInt("id"));
                livros.add(l);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return livros;
    }

    public void remover(int id) {
        // Tabela 'livro' (singular)
        String sql = "DELETE FROM livro WHERE id = ?";

        try (Connection conn = conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Erro ao remover do banco: " + e.getMessage());
        }
    }
}