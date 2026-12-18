package org.example.adm;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.example.Livro;

public class LivroD {

    public void salvar(Livro livro){
        String sql ="INSERT INTO livros (titulo, autor, isbn, disponivel) VALUES (?, ?, ?, ?) ";
         try (Connection conn = Conexao.getConexao();

              PreparedStatement stmt = conn.prepareStatement(sql)) {
             stmt.setString(1, livro.getTitulo());
             stmt.setString(2, livro.getAutor());
             stmt.setString(3, livro.getIsbn());
             stmt.setBoolean(4, livro.getDisponivel());

             stmt.executeUpdate();
             System.out.println("Livro salvo no banco!");
         } catch (SQLException e){
             System.out.println("Erro ao salvar: " + e.getMessage());
         }
    }

















}
