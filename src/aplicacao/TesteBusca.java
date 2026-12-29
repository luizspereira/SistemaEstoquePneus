package aplicacao;

import dao.PneuDAO;
import modelo.Pneu;

import java.util.Optional;

public class TesteBusca {

    public static void main(String[] args) {

        PneuDAO dao = new PneuDAO();

        Optional<Pneu> resultado = dao.buscarPorCodigo(2);

        if (resultado.isPresent()) {

            System.out.println("=== PNEU ENCONTRADO ===");

            System.out.println(resultado.get());

        } else {

            System.out.println("Pneu não encontrado.");
        }
    }
}
