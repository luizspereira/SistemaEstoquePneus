package aplicacao;

import modelo.Estoque;
import modelo.Pneu;

public class Main {

    public static void main(String[] args) {

        Estoque estoque = new Estoque();

        Pneu pneu1 = new Pneu(
                1,
                "Michelin",
                15,
                10,
                450.00
        );

        Pneu pneu2 = new Pneu(
                2,
                "Pirelli",
                16,
                8,
                520.00
        );

        estoque.cadastrar(pneu1);
        estoque.cadastrar(pneu2);

        System.out.println("=== ESTOQUE INICIAL ===");

        for (Pneu pneu : estoque.listar()) {
            System.out.println(pneu);
        }

        estoque.vender(pneu1, 3);

        estoque.adicionarEstoque(pneu2, 5);

        System.out.println("\n=== ESTOQUE ATUALIZADO ===");

        for (Pneu pneu : estoque.listar()) {
            System.out.println(pneu);
        }
    }
}