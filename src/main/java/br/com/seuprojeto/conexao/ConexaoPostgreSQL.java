package br.com.seuprojeto.conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoPostgreSQL {
    // --- INFORMAÇÕES PARA CONEXÃO ---
    // Substitua com as suas informações
    private static final String URL = "jdbc:postgresql://localhost:5432/db_java_crud";
    private static final String USUARIO = "postgres"; // Geralmente "postgres"
    private static final String SENHA = "Galo.298"; // A senha que você definiu na instalação

    // Método para obter uma nova conexão com o banco de dados
    public static Connection getConnection() {
        Connection conexao = null;
        try {
            // Carrega o driver JDBC do PostgreSQL
            Class.forName("org.postgresql.Driver");
            // Tenta estabelecer a conexão
            conexao = DriverManager.getConnection(URL, USUARIO, SENHA);
            System.out.println("Conexão com o PostgreSQL realizada com sucesso!");
        } catch (ClassNotFoundException e) {
            System.err.println("Driver JDBC do PostgreSQL não encontrado! Verifique o build path.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Erro ao conectar com o banco de dados.");
            e.printStackTrace();
        }
        return conexao;
    }
}