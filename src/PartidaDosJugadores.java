public class PartidaDosJugadores {

    private final String jugador1;
    private final String jugador2;
    private int rondaActual;

    public PartidaDosJugadores(String jugador1, String jugador2) {
        this.jugador1 = normalizarNombre(jugador1, "Jugador 1");
        this.jugador2 = normalizarNombre(jugador2, "Jugador 2");
        this.rondaActual = 1;
    }

    private static String normalizarNombre(String nombre, String porDefecto) {
        if (nombre == null || nombre.trim().isEmpty()) {
            return porDefecto;
        }
        return nombre.trim();
    }

    public String getProponenteActual() {
        return (rondaActual % 2 == 1) ? jugador1 : jugador2;
    }

    public String getAdivinadorActual() {
        return (rondaActual % 2 == 1) ? jugador2 : jugador1;
    }

    public void avanzarRonda() {
        rondaActual++;
    }

    public int getRondaActual() {
        return rondaActual;
    }

    public String getJugador1() {
        return jugador1;
    }

    public String getJugador2() {
        return jugador2;
    }

    public static boolean esPalabraValida(String palabra) {
        if (palabra == null) {
            return false;
        }
        String limpia = palabra.trim();
        if (limpia.length() < 2) {
            return false;
        }
        for (int i = 0; i < limpia.length(); i++) {
            if (!Character.isLetter(limpia.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}
