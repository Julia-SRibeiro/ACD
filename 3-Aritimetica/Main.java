package EAD3Aritimetica;

public class Main {
    public static void main(String[] args) {
        // Exemplo 1: (10 + 20) * (50 - 5) = 30 * 45 = 1350
        Expressao expr1 = new Multiplicacao(
            new Soma(new Numero(10), new Numero(20)),
            new Subtracao(new Numero(50), new Numero(5))
        );
        System.out.println("(10 + 20) * (50 - 5) = " + expr1.evaluate());

        // Exemplo 2: 10 + 20 + 30 = 60
        Expressao expr2 = new Soma(new Numero(10), new Numero(20), new Numero(30));
        System.out.println("10 + 20 + 30 = " + expr2.evaluate());

        // Exemplo 3: (10 + 20) * 5 = 150
        Expressao expr3 = new Multiplicacao(
            new Soma(new Numero(10), new Numero(20)),
            new Numero(5)
        );
        System.out.println("(10 + 20) * 5 = " + expr3.evaluate());

        // Exemplo 4: (100 - 20) / (5 + 3) = 80 / 8 = 10
        Expressao expr4 = new Divisao(
            new Subtracao(new Numero(100), new Numero(20)),
            new Soma(new Numero(5), new Numero(3))
        );
        System.out.println("(100 - 20) / (5 + 3) = " + expr4.evaluate());

        // Exemplo 5: ((10 + 20) * 5) - ((100 / 4) + 7) = (30 * 5) - (25 + 7) = 150 - 32 = 118
        Expressao expr5 = new Subtracao(
            new Multiplicacao(
                new Soma(new Numero(10), new Numero(20)),
                new Numero(5)
            ),
            new Soma(
                new Divisao(new Numero(100), new Numero(4)),
                new Numero(7)
            )
        );
        System.out.println("((10 + 20) * 5) - ((100 / 4) + 7) = " + expr5.evaluate());

        // Exemplo 6: [((100 + 13 + 57) - 81) * (6 - 8) * (-8) ] / 7
        Expressao expr6 = new Divisao(
            new Multiplicacao(
                new Subtracao(
                    new Soma(
                        new Numero(100),
                        new Numero(13),
                        new Numero(57)
                    ),
                    new Numero(81)
                ),
                new Subtracao(
                    new Numero(6),
                    new Numero(8)
                ),
                new Numero(-8)
            ),
            new Numero(7)
        );
        System.out.println("[(100 + 13 + 57) - 81) * (6 - 8) * (-8) ] / 7 = " + expr6.evaluate());
    }
}