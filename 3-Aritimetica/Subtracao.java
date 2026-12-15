package EAD3Aritimetica;
import java.util.ArrayList;
import java.util.List;

public class Subtracao extends Expressao {
    // ATRIBUTOS
    private List<Expressao> expressao = new ArrayList<>();

    // CONSTRUTOR
    public Subtracao(Expressao minuendo, Expressao subtraendo) {
        this.expressao.add(minuendo);
        this.expressao.add(subtraendo);
    }

    //METODOS
    @Override
    public double evaluate() {
        return expressao.get(0).evaluate() - expressao.get(1).evaluate();
    }
}