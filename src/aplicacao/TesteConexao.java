package aplicacao;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.SQLException;

public class TesteConexao {

    public static void main(String[] args) {

        try (Connection conexao = Conexao.conectar()) {

            System.out.println(
                    "Conexão com MySQL realizada com sucesso!"
            );

        } catch (SQLException | IllegalStateException e) {

            System.out.println(
                    "Erro ao conectar: " + e.getMessage()
            );
        }
    }
}