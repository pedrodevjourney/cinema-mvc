package br.com.cinema.util;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Conexao {
    private static String url;
    private static String user;
    private static String password;

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("Driver MySQL não encontrado! Verifique se a dependência mysql-connector-java está no pom.xml");
            throw new RuntimeException("Driver MySQL não encontrado", e);
        }

        try (InputStream input = Conexao.class
                .getClassLoader()
                .getResourceAsStream("application.properties")) {

            if (input == null) {
                throw new RuntimeException("Arquivo application.properties não encontrado!");
            }

            Properties props = new Properties();
            props.load(input);

            url = props.getProperty("db.url");
            user = props.getProperty("db.user");
            password = props.getProperty("db.pass");

            if (url == null || user == null) {
                throw new RuntimeException("Configurações do banco de dados incompletas no application.properties");
            }

            if (password == null) {
                password = "";
            }

            System.out.println("Configurações do banco carregadas:");
            System.out.println("URL: " + url);
            System.out.println("User: " + user);

        } catch (Exception e) {
            System.err.println("Erro ao carregar configurações do banco: " + e.getMessage());
            throw new RuntimeException("Erro ao carregar configurações do banco", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("Conexão com o banco de dados estabelecida com sucesso!");
            return conn;
        } catch (SQLException e) {
            System.err.println("==========================================");
            System.err.println("ERRO AO CONECTAR COM O BANCO DE DADOS:");
            System.err.println("==========================================");
            System.err.println("URL: " + url);
            System.err.println("User: " + user);
            System.err.println("Erro: " + e.getMessage());
            System.err.println("SQL State: " + e.getSQLState());
            System.err.println("Error Code: " + e.getErrorCode());
            System.err.println("==========================================");

            if (e.getErrorCode() == 1044 || e.getErrorCode() == 1045) {
                System.err.println("SOLUÇÃO:");
                System.err.println("1. Verifique se o usuário e senha estão corretos no application.properties");
                System.err.println("2. Verifique se o banco 'cinema' existe");
                System.err.println("3. Verifique se o MySQL está rodando");
                System.err.println("==========================================");
            }

            throw e;
        }
    }

    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
                System.out.println("Conexão fechada.");
            } catch (SQLException e) {
                System.err.println("Erro ao fechar conexão: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
}
