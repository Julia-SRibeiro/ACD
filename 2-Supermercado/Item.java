package EAD2Supermercado;

public class Item {
    // ATRIBUTOS
    private Produto produto;
    private int quantidade;

    // CONSTRUTOR
    public Item(Produto produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
    }

    // METODOS
    public Produto getProduto() {
        return this.produto;
    }
    public int getQuantidade() {
        return this.quantidade;
    }
    public double calcularSubtotal() {
        return produto.getPreco() * quantidade;
    }
}