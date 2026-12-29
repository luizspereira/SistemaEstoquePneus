package aplicacao;

import dao.PneuDAO;

public class TesteExclusao {

    public static void main(String[] args) {

        PneuDAO dao = new PneuDAO();

        boolean excluido = dao.excluir(4);

        if (excluido) {
            System.out.println(
                    "Pneu excluído com sucesso!"
            );
        } else {
            System.out.println(
                    "Pneu não encontrado."
            );
        }
    }
}