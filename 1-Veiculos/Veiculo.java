package EAD1Veiculos;

public abstract class Veiculo {
    // ATRIBUTOS
    private int passageiros;
    private double ctg; //Capacidade do tanque em galões
    private double mpg; //Milhas por galão
    
    // CONSTRUTOR
    public Veiculo(int passageiros, double ctg, double mpg) {
        this.passageiros = passageiros;
        this.ctg = ctg;
        this.mpg = mpg;
    }

    // METODOS
    public int getPassageiros() {
        return this.passageiros;
    }
    public void setPassageiros(int passageiros) {
        this.passageiros = passageiros;
    }

    public double getCtg() {
        return this.ctg;
    }
    public void setCtg(double ctg) {
        this.ctg = ctg;
    }

    public double getMpg() {
        return this.mpg;
    }
    public void setMpg(double mpg) {
        this.mpg = mpg;
    }

    @Override
    public String toString() {
        return "\nPassageiros: " + passageiros +
            "\nCapacidade do tanque: " + ctg +
            "\nMilhas por galao: " + mpg;
    }
}