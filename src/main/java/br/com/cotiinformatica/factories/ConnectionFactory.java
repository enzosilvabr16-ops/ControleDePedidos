package br.com.cotiinformatica.factories;


import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionFactory {

    //metodo static para retornr uma conexão com bd

    public static Connection getConnection() throws Exception {

        var host = "jdbc:postgressql://localhost:5433/bdpedidos";
        var user = "postgres";
        var pass = "coti";

        return DriverManager.getConnection(host, user, pass);
    }
}
