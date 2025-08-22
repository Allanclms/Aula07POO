abstract class Veiculo {
    public abstract void mover();
}
class Carro extends Veiculo {
    @Override
    public void mover() {
        System.out.println("O carro está se movendo sobre quatro rodas.");
    }
}
class Bicicleta extends Veiculo {
    @Override
    public void mover() {
        System.out.println("A bicicleta está sendo pedalada.");
    }
}

public class exercicio2 {
    public static void moverVeiculo(Veiculo v) {
        v.mover();
    }

    public static void main(String[] args) {
        Veiculo carro = new Carro();
        Veiculo bicicleta = new Bicicleta();
        moverVeiculo(carro);
        moverVeiculo(bicicleta);
    }
}