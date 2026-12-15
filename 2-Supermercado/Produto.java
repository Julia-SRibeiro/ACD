package EAD2Supermercado;

public class Produto {
    // ATRIBUTOS
    private NomeProduto nome;
    private double preco;
    private int qtdEstoque;
    
    // CONSTRUTOR
        public Produto(NomeProduto nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.qtdEstoque = quantidade;
    }

    // METODOS
    public NomeProduto getNome() {
        return this.nome;
    }
    public double getPreco() {
        return this.preco;
    }
    public int getQuantidadeEstoque() {
        return this.qtdEstoque;
    }

    public boolean darBaixaEstoque(int qtdComprada) {
        if (qtdComprada <= qtdEstoque) {
            this.qtdEstoque -= qtdComprada;
            return true;
        }
        return false;
    }
}