import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BancoPalabras banco = new BancoPalabras();
        String palabra = banco.obtenerPalabraAleatoria();
        JuegoAhorcado juego = new JuegoAhorcado(palabra);

        System.out.println("=== JUEGO DEL AHORCADO (v1.0) ===");
        System.out.println("Palabra seleccionada (" + juego.getLongitudPalabra() + " letras):");

        while (!juego.estaPalabraCompleta() && !juego.haAgotadoIntentos()) {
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

        if (juego.estaPalabraCompleta()) {
            System.out.println();
            System.out.println("Palabra completada: " + juego.obtenerPalabraOculta());
        } else if (juego.haAgotadoIntentos()) {
            System.out.println();
            System.out.println(DibujoAhorcado.obtenerDibujo(juego.getIntentosFallidos()));
            System.out.println("Limite de errores alcanzado (" + juego.getIntentosFallidos() + "/"
                    + juego.getMaxIntentos() + ").");
        }

        scanner.close();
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
