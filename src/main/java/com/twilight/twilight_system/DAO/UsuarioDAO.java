package com.twilight.twilight_system.DAO;

import com.twilight.twilight_system.util.ConexaoBanco;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


/**
 * Essa classe tem o objetivo de persistir ...
 * @Author Anne java.doc
 */
public class UsuarioDAO {

    // Utilizado no Login
    public boolean autenticar(String email, String senha) {
        String sql = "SELECT * FROM usuario WHERE email = ? AND senha = ?"; //Evitar SQL injection
        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, email);
            stmt.setString(2, senha);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Erro ao autenticar: " + e.getMessage());
        }
    }

    // Utilizado no Cadastro

    /**
     * Metodo para salvar um novo usuário
     * @param nome Nome do usuário
     * @param email E-mail do usuário
     * @param senha
     */
    public void salvar(String nome, String email, String senha) {
        String sql = "INSERT INTO usuario (nome, email, senha) VALUES (?, ?, ?)";
        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nome);
            stmt.setString(2, email);
            stmt.setString(3, senha);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Erro ao cadastrar: " + e.getMessage());
        }
    }
}