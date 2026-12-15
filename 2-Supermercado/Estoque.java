package EAD2Supermercado;
import java.util.ArrayList;
import java.util.List;

public class Estoque {
    // ATRIBUTOS
    private List<Produto> estoque;

    // CONSTRUTOR
    public Estoque() {
        this.estoque = new ArrayList<>();
        
        this.estoque.add(new Produto(NomeProduto.ARROZ, 25.50, 20));
        this.estoque.add(new Produto(NomeProduto.FEIJÃO, 8.90, 15));
        this.estoque.add(new Produto(NomeProduto.FARINHA, 4.50, 30));
        this.estoque.add(new Produto(NomeProduto.LEITE, 5.20, 50));
    }

    // METODOS
    public Produto getProduto(int index) {
        return this.estoque.get(index);
    }
    public int getSize() {
        return this.estoque.size();
    }
}
