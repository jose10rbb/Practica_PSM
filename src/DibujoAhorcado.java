public class DibujoAhorcado {

    private static final String[] ESTADOS = {
        "  +---+\n"
      + "  |   |\n"
      + "      |\n"
      + "      |\n"
      + "      |\n"
      + "      |\n"
      + "=========",

        "  +---+\n"
      + "  |   |\n"
      + "  O   |\n"
      + "      |\n"
      + "      |\n"
      + "      |\n"
      + "=========",

        "  +---+\n"
      + "  |   |\n"
      + "  O   |\n"
      + "  |   |\n"
      + "      |\n"
      + "      |\n"
      + "=========",

        "  +---+\n"
      + "  |   |\n"
      + "  O   |\n"
      + " /|   |\n"
      + "      |\n"
      + "      |\n"
      + "=========",

        "  +---+\n"
      + "  |   |\n"
      + "  O   |\n"
      + " /|\\  |\n"
      + "      |\n"
      + "      |\n"
      + "=========",

        "  +---+\n"
      + "  |   |\n"
      + "  O   |\n"
      + " /|\\  |\n"
      + " /    |\n"
      + "      |\n"
      + "=========",

        "  +---+\n"
      + "  |   |\n"
      + "  O   |\n"
      + " /|\\  |\n"
      + " / \\  |\n"
      + "      |\n"
      + "========="
    };

    public static String obtenerDibujo(int errores) {
        int indice = Math.max(0, Math.min(errores, ESTADOS.length - 1));
        return ESTADOS[indice];
    }

    public static int getMaxErrores() {
        return ESTADOS.length - 1;
    }
}
