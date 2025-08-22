import java.util.ArrayList;
import java.util.List;

abstract class Forma {
    public abstract double area();
}

class Retangulo extends Forma {
    private double largura;
    private double altura;

    public Retangulo(double largura, double altura) {
        this.largura = largura;
        this.altura = altura;
    }

    @Override
    public double area() {
        return largura * altura;
    }
}

class Circulo extends Forma {
    private double raio;

    public Circulo(double raio) {
        this.raio = raio;
    }

    @Override
    public double area() {
        return Math.PI * raio * raio;
    }
}


public class exercicio1 {
    public static void main(String[] args) {
        List<Forma> formas = new ArrayList<>();

        formas.add(new Retangulo(3, 4));
        formas.add(new Retangulo(5, 2));
        formas.add(new Circulo(3));
        formas.add(new Circulo(1.5));
        double areaTotal = 0;
        for (Forma forma : formas) {
            areaTotal += forma.area();
        }
        System.out.printf("Área total das formas: %.2f\n", areaTotal);
    }
}