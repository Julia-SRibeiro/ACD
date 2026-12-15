package EAD1Veiculos;

public class OffRoad extends Veiculo{
    // ATRIBUTO
    private double dvs;
    
    // CONTRUTOR
    public OffRoad(int passageiros, double ctg, double mpg, double dvs) {
        super(passageiros, ctg, mpg);
        this.dvs = dvs;
    }

    // METODOS
    public double getDvs() {
        return this.dvs;
    }
    public void setDvs(double dvs) {
        this.dvs = dvs;
    }

    @Override
    public String toString() {
        return super.toString() + "\nDistancia do solo: " + dvs;
    }
}