package EAD2Supermercado;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        Estoque estoque= new Estoque();
        Pedido pedido = null;
        int opcao = -1;

        while (opcao != 0) {
            System.out.println(
                "\n<--- MENU SUPERMERCADO --->\n" +
                "1) Novo pedido\n" +
                "2) Realizar pagamento\n" +
                "0) Sair\n" +
                "Escolha uma opção: "
            );
            opcao = leitor.nextInt();
            leitor.nextLine(); // Limpa buffer

            switch (opcao) {
                case 1:
                    if (pedido != null && !pedido.pago()) {
                        System.out.println("Há um pedido não pago. Pague o pedido atual antes de iniciar novo pedido.");
                        break;
                    }
                    System.out.println("\n--- NOVO PEDIDO ---");

                    // Dados do cliente
                    System.out.println("--- Dados pessoais ---");
                    System.out.println("Nome: ");
                    String nome = leitor.nextLine();
                    System.out.println("cpf: ");
                    String cpf = leitor.nextLine();
                    Cliente cliente = new Cliente(nome, cpf);

                    // Pedido
                    pedido = new Pedido(cliente);
                    int continuar = 1;
                    while (continuar == 1) {
                        System.out.println("\n--- PRODUTOS DISPONÍVEIS ---");
                        for (int i=0; i < estoque.getSize(); i++) {
                            Produto p = estoque.getProduto(i);
                            System.out.printf("%d) %s - R$ %.2f (Estoque: %d)\n", i + 1, p.getNome(), p.getPreco(), p.getQuantidadeEstoque());
                        }
                        System.out.print("Selecione o número do produto: ");
                        int produtoID = leitor.nextInt() - 1;
                        leitor.nextLine();
                        if (produtoID >= 0 && produtoID < estoque.getSize()) {
                            System.out.print("Quantidade desejada: ");
                            int qtd = leitor.nextInt();
                            leitor.nextLine();
                            if(qtd > 0) {
                                pedido.adicionarItem(estoque.getProduto(produtoID), qtd); 
                            } else {
                                System.out.println("Quantidade inválida!\n");
                            }
                        } else {
                            System.out.println("Produto inválido!\n");
                            leitor.nextLine();
                        }

                        System.out.print(
                            "Deseja adicionar mais produtos? \n" +
                            "1- Sim\n" +
                            "0- Nao\n"
                        );
                        continuar = leitor.nextInt();
                        leitor.nextLine();
                    }
                break;
                case 2:
                    if (pedido == null) {
                        System.out.println("Nenhum pedido ativo. Crie um novo pedido primeiro.");
                        break;
                    } else if (pedido.getItens().isEmpty()) {
                        System.out.println("O pedido está vazio. Adicione itens antes de pagar.");
                        break;
                    } else if (pedido.pago()) {
                        System.out.println("O pedido atual já foi pago!");
                        break;
                    }

                    System.out.println(
                        "\n--- REALIZAR PAGAMENTO ---\n" +
                        "Total do Pedido: R$ " + pedido.calcularTotalPedido() + "\n" +
                        "\nFormas de Pagamento:\n" +
                        "1) DINHEIRO\n" + 
                        "2) CHEQUE\n" +
                        "3) CARTAO\n" +
                        "Escolha a forma de pagamento: "
                    );
                    int forma = leitor.nextInt();
                    leitor.nextLine();
                    if (forma >= 1 && forma <= TipoPagamento.values().length) {
                        TipoPagamento formaEscolhida = TipoPagamento.values()[forma - 1];
                        pedido.setPagamento(formaEscolhida);
                    } else {System.out.println("Opção inválida!");}

                    if (pedido.getPagamento() != null) {
                        pedido.realizarPagamento();
                    }
                break;
                case 0: System.out.println("Encerrando sistema.\n"); break;
                default: System.out.println("Opção inválida! Tente novamente.\n");
            }
        }
        leitor.close();
    }
}