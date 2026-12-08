
package br.com.agendamento.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    public static Connection conectar() throws SQLException {

        String url = "jdbc:mysql://localhost:3306/sistema_agendamento";
        String usuario = "root";
        String senha = System.getenv("DB_PASSWORD");

        if (senha == null || senha.isBlank()) {
            throw new SQLException(
                    "Variável de ambiente DB_PASSWORD não configurada."
            );
        }

        return DriverManager.getConnection(url, usuario, senha);
    }
}

