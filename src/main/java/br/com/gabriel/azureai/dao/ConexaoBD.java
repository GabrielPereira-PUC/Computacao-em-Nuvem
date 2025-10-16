package br.com.gabriel.azureai.dao;
//teste
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBD {
    private static final String URL = "jdbc:postgresql://atividadeti2.postgres.database.azure.com:5432/projeto";
    private static final String USER = "adm";
    private static final String PASSWORD = "@Pucminas";

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
