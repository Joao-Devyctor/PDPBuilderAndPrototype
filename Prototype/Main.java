package Prototype;

public class Main {
    public static void main(String[] args) {
        Circulo circuloOriginal = new Circulo( 10, 20, 50, "Vermelho" );
        circuloOriginal.desenhar();


        Circulo circuloCopiado = (Circulo) circuloOriginal.clone();

        circuloCopiado.desenhar();
    }
}
