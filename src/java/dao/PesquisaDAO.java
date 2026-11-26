package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Pesquisa;
import util.FabricaConexao;

public class PesquisaDAO {

    public void cadastrar(Pesquisa p) {
        String sql = "INSERT INTO pesquisa_acai (nome_entrevistado, q1, q2, q3, q4, q5, q6, q7, q8) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = FabricaConexao.getConnection(); PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, p.getNomeEntrevistado());
            stmt.setInt(2, p.getQ1()); stmt.setInt(3, p.getQ2()); stmt.setInt(4, p.getQ3()); stmt.setInt(5, p.getQ4());
            stmt.setInt(6, p.getQ5()); stmt.setInt(7, p.getQ6()); stmt.setInt(8, p.getQ7()); stmt.setInt(9, p.getQ8());
            stmt.executeUpdate();
        } catch (Exception e) { System.out.println("Erro ao guardar: " + e.getMessage()); }
    }

    public List<Pesquisa> listarTodas() {
        List<Pesquisa> lista = new ArrayList<>();
        String sql = "SELECT * FROM pesquisa_acai";
        try (Connection con = FabricaConexao.getConnection(); PreparedStatement stmt = con.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Pesquisa p = new Pesquisa();
                p.setId(rs.getInt("id"));
                p.setNomeEntrevistado(rs.getString("nome_entrevistado"));
                p.setQ1(rs.getInt("q1")); p.setQ2(rs.getInt("q2")); p.setQ3(rs.getInt("q3")); p.setQ4(rs.getInt("q4"));
                p.setQ5(rs.getInt("q5")); p.setQ6(rs.getInt("q6")); p.setQ7(rs.getInt("q7")); p.setQ8(rs.getInt("q8"));
                lista.add(p);
            }
        } catch (Exception e) { System.out.println("Erro ao listar: " + e.getMessage()); }
        return lista;
    }

    public void excluir(int id) {
        String sql = "DELETE FROM pesquisa_acai WHERE id = ?";
        try (Connection con = FabricaConexao.getConnection(); PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (Exception e) { System.out.println("Erro ao excluir: " + e.getMessage()); }
    }

    public Pesquisa buscarPorId(int id) {
        Pesquisa p = new Pesquisa();
        String sql = "SELECT * FROM pesquisa_acai WHERE id = ?";
        try (Connection con = FabricaConexao.getConnection(); PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    p.setId(rs.getInt("id"));
                    p.setNomeEntrevistado(rs.getString("nome_entrevistado"));
                    p.setQ1(rs.getInt("q1")); p.setQ2(rs.getInt("q2")); p.setQ3(rs.getInt("q3")); p.setQ4(rs.getInt("q4"));
                    p.setQ5(rs.getInt("q5")); p.setQ6(rs.getInt("q6")); p.setQ7(rs.getInt("q7")); p.setQ8(rs.getInt("q8"));
                }
            }
        } catch (Exception e) { System.out.println("Erro ao buscar: " + e.getMessage()); }
        return p;
    }

    public void atualizar(Pesquisa p) {
        String sql = "UPDATE pesquisa_acai SET nome_entrevistado=?, q1=?, q2=?, q3=?, q4=?, q5=?, q6=?, q7=?, q8=? WHERE id=?";
        try (Connection con = FabricaConexao.getConnection(); PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, p.getNomeEntrevistado());
            stmt.setInt(2, p.getQ1()); stmt.setInt(3, p.getQ2()); stmt.setInt(4, p.getQ3()); stmt.setInt(5, p.getQ4());
            stmt.setInt(6, p.getQ5()); stmt.setInt(7, p.getQ6()); stmt.setInt(8, p.getQ7()); stmt.setInt(9, p.getQ8());
            stmt.setInt(10, p.getId());
            stmt.executeUpdate();
        } catch (Exception e) { System.out.println("Erro ao atualizar: " + e.getMessage()); }
    }
}