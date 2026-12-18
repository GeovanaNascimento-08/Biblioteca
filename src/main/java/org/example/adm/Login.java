package org.example.adm;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Login {

    public static void Logar(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o login do administrador: ");
        String login = scanner.nextLine();

        System.out.print("Digite a senha do administrador: ");
        String senha = scanner.nextLine();

        String sql = "SELECT * FROM administradores WHERE login = ? AND senha = ?";

        try (Connection conn = Conexao.getConexao(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, login);
            stmt.setString(2, senha);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                System.out.println("Login bem-sucedido!");
                // Aqui você pode adicionar a lógica para acessar o sistema após o login bem-sucedido
            } else {
                System.out.println("Login ou senha incorretos.");
            }
        } catch (SQLException e) {
            System.out.println("Erro ao conectar ao banco de dados: " + e.getMessage());
        }
    }
}

