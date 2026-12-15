package EAD2Supermercado;

public class Cliente {
    // ATRIBUTOS
    private String nome;
    private String cpf;
    
    //CONSTRUTOR
    public Cliente(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    // METODOS
    public String getNome() {
        return this.nome;
    }
    public String getCpf() {
        return this.cpf;
    }
}