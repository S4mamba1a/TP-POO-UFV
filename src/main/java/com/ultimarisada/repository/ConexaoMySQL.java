package com.ultimarisada.repository;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoMySQL{
    private static final String URL = "jdbc:mysql://localhost:3306/ultimarisada?useSSL=false&serverTimezone=UTC";
    //private static final String USER = "usuario_java";
    //private static final String PASSWORD = "senha_provisoria";
    private static final String USER = "root";
    private static final String PASSWORD = "Mysql@2026";
    public static Connection obterConexao() throws SQLException{
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("driver jdbc nao foi encontrado na sua biblioteca do projeto", e);
        }
        String urlBancoTestes = System.getProperty("dbTeste");
        if(urlBancoTestes == null){ //banco de dados normal da aplicação
            return DriverManager.getConnection(URL, USER, PASSWORD);
        }
        else{ //banco de dados usado nos testes unitários
            return DriverManager.getConnection(urlBancoTestes, "sa", "");
        }
    }
}