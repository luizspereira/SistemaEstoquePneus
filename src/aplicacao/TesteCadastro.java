package aplicacao;

import dao.PneuDAO;
import modelo.Pneu;

public class TesteCadastro {

    public static void main(String[] args) {

        Pneu pneu = new Pneu(
                2,
                "Pirelli",
                16,
                8,
                520.00
        );

        PneuDAO dao = new PneuDAO();

        dao.cadastrar(pneu);
    }
}