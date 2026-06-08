package br.com.viduink.api_produtos_remaster.factories;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionFactory {

    //Metodo para retornar conexão com o banco de Dados do PostgreSQL:
    public Connection getConnection() throws Exception {
        var host = "jdbc:postgresql://localhost:5434/bd_apiprodutos";
        var user = "vidu";
        var pass = "Vidu2026";

        return DriverManager.getConnection(host, user, pass);
    }

}
