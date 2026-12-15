package EAD3Aritimetica;

public class Numero extends Expressao {
    // ATRIBUTOS
    private double valor;

    // CONSTRUTOR
    public Numero(double valor) {
        this.valor = valor;
    }

    // METODOS
    @Override
    public double evaluate() {
        return this.valor;
    }
}