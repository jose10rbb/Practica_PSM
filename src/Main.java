import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BancoPalabras banco = new BancoPalabras();
        String palabra = banco.obtenerPalabraAleatoria();
        JuegoAhorcado juego = new JuegoAhorcado(palabra);

        System.out.println("=== JUEGO DEL AHORCADO (v1.0) ===");
        System.out.println("Palabra seleccionada (" + juego.getLongitudPalabra() + " letras):");

        while (!juego.estaTerminado()) {
            System.out.println();
            System.out.println(DibujoAhorcado.obtenerDibujo(juego.getIntentosFallidos()));
            System.out.println("Palabra: " + juego.obtenerPalabraOculta());
            System.out.println("Errores: " + juego.getIntentosFallidos() + "/" + juego.getMaxIntentos()
                    + " (restantes: " + juego.getIntentosRestantes() + ")");
            System.out.println("Letras probadas: " + juego.obtenerLetrasProbadas());

            char letra = leerLetra(scanner);
            if (letra == '\0' || letra == '0') {
                System.out.println("Partida interrumpida.");
                break;
            }

            boolean acierto = juego.probarLetra(letra);
            if (acierto) {
                System.out.println("Acierto: la letra '" + letra + "' aparece en la palabra.");
            } else {
                System.out.println("La letra '" + letra + "' no esta en la palabra.");
            }
        }

        mostrarResultadoFinal(juego);

        scanner.close();
    }

    private static void mostrarResultadoFinal(JuegoAhorcado juego) {
        if (juego.estaGanado()) {
            System.out.println();
            System.out.println(DibujoAhorcado.obtenerDibujo(juego.getIntentosFallidos()));
            System.out.println("=== VICTORIA ===");
            System.out.println("Has adivinado la palabra: " + juego.getPalabraSecreta());
            System.out.println("Errores cometidos: " + juego.getIntentosFallidos() + "/" + juego.getMaxIntentos());
        } else if (juego.estaPerdido()) {
            System.out.println();
            System.out.println(DibujoAhorcado.obtenerDibujo(juego.getIntentosFallidos()));
            System.out.println("=== DERROTA ===");
            System.out.println("Has agotado los " + juego.getMaxIntentos() + " intentos fallidos.");
            System.out.println("La palabra secreta era: " + juego.getPalabraSecreta());
        }
    }

    private static char leerLetra(Scanner scanner) {
        while (true) {
            System.out.print("Introduce una letra (o 0 para salir): ");
            if (!scanner.hasNextLine()) {
                return '\0';
            }
            String entrada = scanner.nextLine().trim();
            if (entrada.equals("0")) {
                return '0';
            }
            if (entrada.length() == 1 && Character.isLetter(entrada.charAt(0))) {
                return Character.toUpperCase(entrada.charAt(0));
            }
            System.out.println("Entrada no valida. Introduce una unica letra.");
        }
    }
}
