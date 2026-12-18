package org.example.adm;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.DriverManager;

public class Conexao {
    private static final String URL = "jdbc:mysql://localhost:3306/biblioteca";
    private static final String USUARIO = "root";
    private static final String SENHA = "Geogeo.15@";


    public static Connection getConexao() throws SQLException{
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }

}
