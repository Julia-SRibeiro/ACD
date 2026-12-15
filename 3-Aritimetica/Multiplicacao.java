package EAD3Aritimetica;
import java.util.ArrayList;
import java.util.List;

public class Multiplicacao extends Expressao {
    // ATRIBUTOS
    private List<Expressao> expressao = new ArrayList<>();

    // CONSTRUTOR
    public Multiplicacao(Expressao... expressao) {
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
        if (expressao.isEmpty()) return 0;
        double total = 1;
        for (Expressao e : expressao) {
            total *= e.evaluate();
        }
        return total;
    }
}