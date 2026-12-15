package EAD3Aritimetica;
import java.util.ArrayList;
import java.util.List;

public class Divisao extends Expressao {
    // ATRIBUTOS
    private List<Expressao> expressao = new ArrayList<>();

    // CONSTRUTOR
    public Divisao(Expressao dividendo, Expressao divisor) {
        this.expressao.add(dividendo);
        this.expressao.add(divisor);
    }

    //METODOS
    @Override
    public double evaluate() {
        double divisorVal = expressao.get(1).evaluate();
        if (divisorVal == 0) {
            throw new ArithmeticException("Divisão por zero não é permitida.");
        }
        return expressao.get(0).evaluate() / divisorVal;
    }
}