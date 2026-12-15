import java.io.Console;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            System.out.println();
            System.out.println("=== JUEGO DEL AHORCADO (v1.1) ===");
            System.out.println("1. Partida contra el sistema (1 jugador)");
            System.out.println("2. Competicion 2 jugadores (al mejor de 5)");
            System.out.println("0. Salir");
            System.out.print("Elige una opcion: ");

            if (!scanner.hasNextLine()) {
                break;
            }
            String opcion = scanner.nextLine().trim();

            if (opcion.equals("1")) {
                jugarContraSistema(scanner);
            } else if (opcion.equals("2")) {
                jugarDosJugadores(scanner);
            } else if (opcion.equals("0")) {
                System.out.println("Hasta pronto.");
                salir = true;
            } else {
                System.out.println("Opcion no valida. Elige 1, 2 o 0.");
            }
        }

        scanner.close();
    }

    private static void jugarContraSistema(Scanner scanner) {
        BancoPalabras banco = new BancoPalabras();
        String palabra = banco.obtenerPalabraAleatoria();
        JuegoAhorcado juego = new JuegoAhorcado(palabra);

        System.out.println();
        System.out.println("=== MODO 1 JUGADOR ===");
        System.out.println("Palabra seleccionada (" + juego.getLongitudPalabra() + " letras):");
        jugarRonda(scanner, juego);
    }

    private static void jugarDosJugadores(Scanner scanner) {
        System.out.println();
        System.out.println("=== COMPETICION 2 JUGADORES (AL MEJOR DE 5) ===");
        String j1 = leerNombreJugador(scanner, "Nombre del Jugador 1", "Jugador 1");
        String j2 = leerNombreJugador(scanner, "Nombre del Jugador 2", "Jugador 2");
        PartidaDosJugadores partida = new PartidaDosJugadores(j1, j2);
        System.out.println("Gana el primero que consiga " + partida.getVictoriasParaGanar() + " victorias.");

        while (!partida.hayGanador()) {
            System.out.println();
            System.out.println("--- Ronda " + partida.getRondaActual() + " de " + partida.getMaxRondas() + " ---");
            System.out.println("Marcador: " + partida.obtenerMarcador());
            System.out.println("Propone palabra: " + partida.getProponenteActual());
            System.out.println("Adivina: " + partida.getAdivinadorActual());

            String palabraSecreta = leerPalabraSecreta(scanner, partida.getProponenteActual());
            if (palabraSecreta == null) {
                System.out.println("Competicion interrumpida.");
                return;
            }

            JuegoAhorcado juego = new JuegoAhorcado(palabraSecreta);
            System.out.println("Turno de " + partida.getAdivinadorActual() + ". Palabra de "
                    + juego.getLongitudPalabra() + " letras:");

            boolean completada = jugarRonda(scanner, juego);
            if (!completada) {
                System.out.println("Competicion interrumpida.");
                return;
            }

            String ganadorRonda = partida.registrarResultadoRonda(juego.estaGanado());
            System.out.println("Punto para " + ganadorRonda + "! Marcador: " + partida.obtenerMarcador());
        }

        if (partida.hayGanador()) {
            System.out.println();
            System.out.println("=== FIN DE LA COMPETICION ===");
            System.out.println("Marcador final: " + partida.obtenerMarcador());
            System.out.println("Rondas jugadas: " + partida.getRondasJugadas() + "/" + partida.getMaxRondas());
            System.out.println("Ganador: " + partida.getGanador());
        }
    }

    private static boolean jugarRonda(Scanner scanner, JuegoAhorcado juego) {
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
                return false;
            }
            if (juego.yaProbada(letra)) {
                System.out.println("La letra '" + letra + "' ya fue probada. No consume ningun intento.");
                continue;
            }

            boolean acierto = juego.probarLetra(letra);
            if (acierto) {
                System.out.println("Acierto: la letra '" + letra + "' aparece en la palabra.");
            } else {
                System.out.println("La letra '" + letra + "' no esta en la palabra.");
            }
        }

        mostrarResultadoFinal(juego);
        return true;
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

    private static String leerNombreJugador(Scanner scanner, String etiqueta, String defecto) {
        System.out.print(etiqueta + " (Enter para '" + defecto + "'): ");
        if (!scanner.hasNextLine()) {
            return defecto;
        }
        String nombre = scanner.nextLine().trim();
        return nombre.isEmpty() ? defecto : nombre;
    }

    private static String leerPalabraSecreta(Scanner scanner, String proponente) {
        Console console = System.console();
        while (true) {
            String entrada;
            if (console != null) {
                char[] chars = console.readPassword(
                        proponente + ", introduce la palabra secreta (no se mostrara en pantalla): ");
                if (chars == null) {
                    return null;
                }
                entrada = new String(chars);
            } else {
                System.out.print(proponente + ", introduce la palabra secreta (se ocultara tras confirmar): ");
                if (!scanner.hasNextLine()) {
                    return null;
                }
                entrada = scanner.nextLine();
            }

            if (PartidaDosJugadores.esPalabraValida(entrada)) {
                if (console == null) {
                    limpiarConsola();
                }
                return entrada.trim().toUpperCase();
            }
            System.out.println("Palabra no valida. Debe tener al menos 2 letras y solo caracteres alfabeticos.");
        }
    }

    private static void limpiarConsola() {
        for (int i = 0; i < 30; i++) {
            System.out.println();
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
