package modelo;

public class Pneu {

    private long codigo;
    private String marca;
    private int aro;
    private int quantidade;
    private double preco;

    public Pneu(long codigo, String marca, int aro,
                int quantidade, double preco) {

        if (codigo <= 0) {
            throw new IllegalArgumentException(
                    "O código deve ser maior que zero."
            );
        }

        if (marca == null || marca.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "A marca deve ser informada."
            );
        }

        if (aro <= 0) {
            throw new IllegalArgumentException(
                    "O aro deve ser maior que zero."
            );
        }

        if (quantidade < 0) {
            throw new IllegalArgumentException(
                    "A quantidade não pode ser negativa."
            );
        }

        if (!Double.isFinite(preco) || preco < 0) {
            throw new IllegalArgumentException(
                    "O preço deve ser um número válido e não negativo."
            );
        }

        this.codigo = codigo;
        this.marca = marca.trim();
        this.aro = aro;
        this.quantidade = quantidade;
        this.preco = preco;
    }

    public long getCodigo() {
        return codigo;
    }

    public String getMarca() {
        return marca;
    }

    public int getAro() {
        return aro;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public double getPreco() {
        return preco;
    }

    public void vender(int quantidadeVendida) {

        if (quantidadeVendida <= 0) {
            throw new IllegalArgumentException(
                    "A quantidade vendida deve ser maior que zero."
            );
        }

        if (quantidadeVendida > quantidade) {
            throw new IllegalArgumentException(
                    "Estoque insuficiente. Disponível: " + quantidade
            );
        }

        quantidade -= quantidadeVendida;
    }

    public void adicionarEstoque(int quantidadeChegando) {

        if (quantidadeChegando <= 0) {
            throw new IllegalArgumentException(
                    "A quantidade adicionada deve ser maior que zero."
            );
        }

        quantidade = Math.addExact(quantidade, quantidadeChegando);
    }

    @Override
    public String toString() {
        return "Código: " + codigo +
                " | Marca: " + marca +
                " | Aro: " + aro +
                " | Quantidade: " + quantidade +
                " | Preço: R$ " + preco;
    }
}
