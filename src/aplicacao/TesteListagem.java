package aplicacao;

import dao.PneuDAO;
import modelo.Pneu;

import java.util.List;


public class TesteListagem {
    public static void main(String[] args) {

        PneuDAO dao = new PneuDAO();

        List<Pneu> pneus = dao.listar();

        System.out.println("=== PNEUS CADASTRADOS ===");

        for (Pneu pneu : pneus) {
            System.out.println(pneu);
        }
    }
}
