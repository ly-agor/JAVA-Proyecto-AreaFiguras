import java.util.ArrayList;

public class Main {
    static void main(String[] args) {

        ArrayList<Figura> figuras = new ArrayList<>();

        figuras.add(new Rectangulo(6, 3));
        figuras.add(new Triangulo(6, 5));
        figuras.add(new Triangulo(2, 8.4));
        figuras.add(new Circulo(2.5));
        figuras.add(new Circulo(5.7));
        figuras.add(new Rectangulo(2.5, 8.7));

        for (Figura n:figuras){
            System.out.println(n + " -> Área: " + n.calcularArea());
        }

    }
}
