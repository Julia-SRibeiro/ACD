package EAD3Aritimetica;
import java.util.ArrayList;

public class Soma extends Expressao {
    // ATRIBUTOS
    private ArrayList<Expressao> expressao = new ArrayList<>();

    // CONSTRUTOR
    public Soma(Expressao... expressao) { // "..." permite multiplos operandos separados por vísgula
        for (Expressao e : expressao) {
            this.expressao.add(e);
        }
    }

    //METODOS
    public void addExpressao(Expressao e) {
        this.expressao.add(e);
    }

    @Override
    public double evaluate() {
        double total = 0;
        for (Expressao e : expressao) { 
            total += e.evaluate(); // Polimorfismo: calcula recursivamente
        }
        return total;
    }
}