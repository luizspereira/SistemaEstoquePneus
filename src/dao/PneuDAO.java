package dao;

import conexao.Conexao;
import modelo.Pneu;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PneuDAO {

    // CADASTRAR PNEU
    public void cadastrar(Pneu pneu) {

        String sql = """
                INSERT INTO pneus
                (codigo, marca, aro, quantidade, preco)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (
                Connection conexao = Conexao.conectar();
                PreparedStatement stmt =
                        conexao.prepareStatement(sql)
        ) {

            stmt.setLong(1, pneu.getCodigo());
            stmt.setString(2, pneu.getMarca());
            stmt.setInt(3, pneu.getAro());
            stmt.setInt(4, pneu.getQuantidade());
            stmt.setDouble(5, pneu.getPreco());

            stmt.executeUpdate();

            System.out.println(
                    "Pneu cadastrado no banco com sucesso!"
            );

        } catch (SQLException e) {

            throw new RuntimeException(
                    "Erro ao cadastrar pneu no banco de dados.",
                    e
            );
        }
    }

    // LISTAR PNEUS
    public List<Pneu> listar() {

        List<Pneu> pneus = new ArrayList<>();

        String sql = "SELECT * FROM pneus";

        try (
                Connection conexao = Conexao.conectar();
                PreparedStatement stmt =
                        conexao.prepareStatement(sql);
                ResultSet resultado = stmt.executeQuery()
        ) {

            while (resultado.next()) {

                Pneu pneu = new Pneu(
                        resultado.getLong("codigo"),
                        resultado.getString("marca"),
                        resultado.getInt("aro"),
                        resultado.getInt("quantidade"),
                        resultado.getDouble("preco")
                );

                pneus.add(pneu);
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                    "Erro ao listar pneus do banco de dados.",
                    e
            );
        }

        return pneus;
    }
    // BUSCAR PNEU PELO CÓDIGO
    public Optional<Pneu> buscarPorCodigo(long codigo) {

        if (codigo <= 0) {
            throw new IllegalArgumentException(
                    "O código deve ser maior que zero."
            );
        }

        String sql = """
            SELECT codigo, marca, aro, quantidade, preco
            FROM pneus
            WHERE codigo = ?
            """;

        try (
                Connection conexao = Conexao.conectar();
                PreparedStatement stmt =
                        conexao.prepareStatement(sql)
        ) {

            stmt.setLong(1, codigo);

            try (ResultSet resultado = stmt.executeQuery()) {

                if (resultado.next()) {

                    Pneu pneu = new Pneu(
                            resultado.getLong("codigo"),
                            resultado.getString("marca"),
                            resultado.getInt("aro"),
                            resultado.getInt("quantidade"),
                            resultado.getDouble("preco")
                    );

                    return Optional.of(pneu);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Erro ao buscar pneu pelo código.",
                    e
            );
        }

        return Optional.empty();
    }
    // ATUALIZAR PNEU
    public boolean atualizar(Pneu pneu) {

        if (pneu == null) {
            throw new IllegalArgumentException(
                    "O pneu não pode ser nulo."
            );
        }

        String sql = """
            UPDATE pneus
            SET marca = ?,
                aro = ?,
                quantidade = ?,
                preco = ?
            WHERE codigo = ?
            """;

        try (
                Connection conexao = Conexao.conectar();
                PreparedStatement stmt =
                        conexao.prepareStatement(sql)
        ) {

            stmt.setString(1, pneu.getMarca());
            stmt.setInt(2, pneu.getAro());
            stmt.setInt(3, pneu.getQuantidade());
            stmt.setDouble(4, pneu.getPreco());
            stmt.setLong(5, pneu.getCodigo());

            int linhasAfetadas = stmt.executeUpdate();

            return linhasAfetadas > 0;

        } catch (SQLException e) {

            throw new RuntimeException(
                    "Erro ao atualizar pneu no banco de dados.",
                    e
            );
        }
    }
    public boolean excluir(long codigo) {

        if (codigo <= 0) {
            throw new IllegalArgumentException(
                    "O código deve ser maior que zero."
            );
        }

        String sql = "DELETE FROM pneus WHERE codigo = ?";

        try (
                Connection conexao = Conexao.conectar();
                PreparedStatement stmt =
                        conexao.prepareStatement(sql)
        ) {

            stmt.setLong(1, codigo);

            int linhasAfetadas = stmt.executeUpdate();

            return linhasAfetadas > 0;

        } catch (SQLException e) {

            throw new RuntimeException(
                    "Erro ao excluir pneu do banco de dados.",
                    e
            );
        }
    }
}
