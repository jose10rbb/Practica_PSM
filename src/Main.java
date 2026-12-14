public class Main {

    public static void main(String[] args) {
        BancoPalabras banco = new BancoPalabras();
        String palabra = banco.obtenerPalabraAleatoria();
        JuegoAhorcado juego = new JuegoAhorcado(palabra);

        System.out.println("=== JUEGO DEL AHORCADO (v1.0) ===");
        System.out.println("Palabra seleccionada (" + juego.getLongitudPalabra() + " letras):");
        System.out.println(juego.obtenerPalabraOculta());
    }
}
