// Herança com veículos - Julia Ribeiro

package EAD1Veiculos;

public class Main {
    public static void main(String[] args) {
        // CRIANDO OBJETOS
        Caminhao caminhaoOne = new Caminhao(3, 80, 8.5, 44000);
        OffRoad offRoadOne = new OffRoad(4, 20, 15.0, 9.5);

        // EXIBINDO OBJETOS
        System.out.println("\nCAMINHAO 1" + caminhaoOne);
        System.out.println("\nOFF-ROAD 1" + offRoadOne);
    }
}