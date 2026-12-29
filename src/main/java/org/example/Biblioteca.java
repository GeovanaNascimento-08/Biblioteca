package org.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import org.example.adm.Conexao;

public class Biblioteca {
    private ArrayList<Livro> livros;

    public Biblioteca() {
        livros = new ArrayList<>();
    }

    public void adicionarLivro(Livro livro) {
        livros.add(livro);
    }

    public void listarLivros() {
        String sql = "SELECT titulo, disponivel FROM livros ORDER BY titulo";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                String status = rs.getBoolean("disponivel") ? "disponível" : "emprestado";
                System.out.println(rs.getString("titulo") + " - " + status);
            }
        } catch (SQLException e) {
            System.out.println("Erro no banco: " + e.getMessage());
        }
    }

    public Livro buscarLivro(String titulo) {
        for (Livro livro : livros) {
            if (livro.getTitulo().equalsIgnoreCase(titulo)) {
                return livro;
            }
        }
        return null;
    }

    public boolean emprestarNoBanco(String titulo) {
        return mudarStatus(titulo, false);
    }

    public boolean devolverNoBanco(String titulo) {
        return mudarStatus(titulo, true);
    }

    private boolean mudarStatus(String titulo, boolean disponivel) {
        String sql = "UPDATE livros SET disponivel = ? "
                   + "WHERE TRIM(titulo) = ? AND disponivel = ?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setBoolean(1, disponivel);
            pstmt.setString(2, titulo.trim());
            pstmt.setBoolean(3, !disponivel);

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erro no banco: " + e.getMessage());
            return false;
        }
    }

    public void diagnostico(String digitado) {
        String sql = "SELECT titulo, disponivel FROM livros";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            System.out.println("Digitado: [" + digitado + "] " + digitado.length());

            while (rs.next()) {
                String t = rs.getString("titulo");
                System.out.println("Banco: [" + t + "] " + t.length()
                        + " disponivel=" + rs.getString("disponivel"));
            }
        } catch (SQLException e) {
            System.out.println("Erro no banco: " + e.getMessage());
        }
    }
}