import java.util.Random;

public class BancoPalabras {

    private static final String[] PALABRAS = {
        "JAVA", "ALGORITMO", "COMPILADOR", "VARIABLE", "METODO", "CLASE",
        "OBJETO", "HERENCIA", "INTERFAZ", "PROYECTO", "SOFTWARE", "CALIDAD",
        "METRICA", "PROCESO", "PRUEBA", "VERSION", "CONSOLA", "TECLADO"
    };

    private final Random random;

    public BancoPalabras() {
        this.random = new Random();
    }

    public String obtenerPalabraAleatoria() {
        return PALABRAS[random.nextInt(PALABRAS.length)];
    }

    public int getTotalPalabras() {
        return PALABRAS.length;
    }
}
