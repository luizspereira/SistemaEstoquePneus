package conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    private static final String URL =
            "jdbc:mysql://localhost:3306/estoque_pneus";

    private static final String USUARIO = "root";

    public static Connection conectar() throws SQLException {

        String senha = System.getenv("DB_PASSWORD");

        if (senha == null || senha.isBlank()) {
            throw new IllegalStateException(
                    "A variável DB_PASSWORD não foi configurada."
            );
        }

        return DriverManager.getConnection(
                URL,
                USUARIO,
                senha
        );
    }
}