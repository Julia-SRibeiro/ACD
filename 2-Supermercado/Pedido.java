package EAD2Supermercado;
import java.util.ArrayList;
import java.util.List;

public class Pedido {
    // ATRIBUTOS
    private Cliente cliente;
    private List<Item> itens; // Lista de itens
    private TipoPagamento pagamento;
    private boolean pago;


    // CONSTRUTOR
    public Pedido(Cliente cliente) {
        this.cliente = cliente;
        this.pagamento = null;
        this.itens = new ArrayList<>(); // Inicializa a lista vazia
    }


    // METODOS
    public List<Item> getItens() {
        return itens;
    }
    public TipoPagamento getPagamento() {
        return this.pagamento;
    }
    public void setPagamento(TipoPagamento pagamento) {
        this.pagamento = pagamento;
    }

    public void adicionarItem(Produto produto, int quantidade) {
         if (produto.darBaixaEstoque(quantidade)) {
            itens.add(new Item(produto, quantidade));
            System.out.println(produto.getNome() + " adicionado!\n");
        } else {
            System.out.println(
                "Estoque insuficiente para " + produto.getNome() + 
                " (Disponível: " + produto.getQuantidadeEstoque() + ")\n");
        }
    }
    
    public double calcularTotalPedido() {
        double total = 0.0;
        
        for(Item item : itens) {
            total += item.calcularSubtotal();
        }
        return total;
    }

    public void realizarPagamento() {
        this.pago = true;

        System.out.println(
            "\n<--- COMPROVANTE DE PAGAMENTO --->\n" +
            "Cliente: " + cliente.getNome() + " - CPF: " + cliente.getCpf() + "\n" +
            "Itens do Pedido:" + "\n" +
            "NOME\t\t" + "QUANTDADE\t" + "PRECO UNI.\t" + "TOTAL\t"
        );
        for (Item item : itens) {
            System.out.printf(
                " - " + item.getProduto().getNome() + "\t" +
                "x" + item.getQuantidade() + "\t \t" +
                "R$ " + item.getProduto().getPreco() + "\t \t" +
                "R$ " + item.calcularSubtotal() + "\n"
            );
        }
        System.out.printf(
            "\nTotal do Pedido: R$ " + calcularTotalPedido() + "\n" +
            "Forma de Pagamento: " + this.pagamento
        );
    }
    public boolean pago() {
        return pago;
    }
}