package EAD1Veiculos;

public class Caminhao extends Veiculo {
    // ATRIBUTO
    private double capacidade;

    // CONSTRUTOR
    public Caminhao(int passageiros, double ctg, double mpg, double capacidade) {
        super(passageiros, ctg, mpg);
        this.capacidade = capacidade;
    }

    // METODOS
    public double getCapacidade() {
        return this.capacidade;
    }
    public void setCapacidade(double capacidade) {
        this.capacidade = capacidade;
    }

    @Override
    public String toString() {
        return super.toString() + "\nCapacidade de carga: " + capacidade;
    }
}