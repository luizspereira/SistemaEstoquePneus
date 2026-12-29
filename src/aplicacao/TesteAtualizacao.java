package aplicacao;

import dao.PneuDAO;
import modelo.Pneu;

public class TesteAtualizacao {

    public static void main(String[] args) {

        PneuDAO dao = new PneuDAO();

        Pneu pneu = new Pneu(
                2,
                "Pirelli",
                16,
                15,
                550.00
        );

        boolean atualizado = dao.atualizar(pneu);

        if (atualizado) {
            System.out.println(
                    "Pneu atualizado com sucesso!"
            );
        } else {
            System.out.println(
                    "Pneu não encontrado."
            );
        }
    }
}
