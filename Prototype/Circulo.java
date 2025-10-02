package Prototype;

public class Circulo implements Forma {
    private int x, y, raio;
    private String cor;

    public Circulo(int x, int y, int raio, String cor) {
        this.x = x;
        this.y = y;
        this.raio = raio;
        this.cor = cor;
    }

    private Circulo(Circulo circulo) {
        this.x = circulo.x;
        this.y = circulo.y;
        this.raio = circulo.raio;
        this.cor = circulo.cor;
    }

    @Override
    public Forma clone() {
        return new Circulo(this);
    }

    @Override
    public void desenhar() {
        System.out.println("Desenhando um círculo em (" + x + "," + y + ") com cor " + cor);
    }
}
