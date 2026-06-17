package com.twilight.twilight_system.DAO;

import com.twilight.twilight_system.Model.LinhaDoTempo;
import com.twilight.twilight_system.util.ConexaoBanco;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LinhaDoTempoDAO {

    // Metodo para salvar uma nova localização no banco
    public void salvar(LinhaDoTempo linha) {
        String sql = "INSERT INTO linha_do_tempo (cidade, ano_chegada) VALUES (?, ?)";

        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, linha.getCidade());
            stmt.setInt(2, linha.getAnoChegada());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Metodo para buscar todas as localizações e carregar na tabela
    public List<LinhaDoTempo> listarTodos() {
        List<LinhaDoTempo> lista = new ArrayList<>();
        String sql = "SELECT * FROM linha_do_tempo ORDER BY ano_chegada DESC";

        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                LinhaDoTempo linha = new LinhaDoTempo();
                linha.setId(rs.getInt("id"));
                linha.setCidade(rs.getString("cidade"));
                linha.setAnoChegada(rs.getInt("ano_chegada"));
                lista.add(linha);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
    public void remover(int id) {
        String sql = "DELETE FROM linha_do_tempo WHERE id = ?";
        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}