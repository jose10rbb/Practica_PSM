public class PartidaDosJugadores {

    public static final int MAX_RONDAS = 5;
    public static final int VICTORIAS_PARA_GANAR = 3;

    private final String jugador1;
    private final String jugador2;
    private int rondaActual;
    private int victoriasJugador1;
    private int victoriasJugador2;

    public PartidaDosJugadores(String jugador1, String jugador2) {
        this.jugador1 = normalizarNombre(jugador1, "Jugador 1");
        this.jugador2 = normalizarNombre(jugador2, "Jugador 2");
        this.rondaActual = 1;
        this.victoriasJugador1 = 0;
        this.victoriasJugador2 = 0;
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

    public String registrarResultadoRonda(boolean adivinadorGano) {
        if (hayGanador()) {
            return null;
        }
        boolean ganaJugador1 = (rondaActual % 2 == 1) ? !adivinadorGano : adivinadorGano;
        String ganadorRonda;
        if (ganaJugador1) {
            victoriasJugador1++;
            ganadorRonda = jugador1;
        } else {
            victoriasJugador2++;
            ganadorRonda = jugador2;
        }
        if (!hayGanador()) {
            rondaActual++;
        }
        return ganadorRonda;
    }

    public int getVictoriasJugador1() {
        return victoriasJugador1;
    }

    public int getVictoriasJugador2() {
        return victoriasJugador2;
    }

    public int getRondasJugadas() {
        return victoriasJugador1 + victoriasJugador2;
    }

    public int getMaxRondas() {
        return MAX_RONDAS;
    }

    public int getVictoriasParaGanar() {
        return VICTORIAS_PARA_GANAR;
    }

    public boolean hayGanador() {
        return victoriasJugador1 >= VICTORIAS_PARA_GANAR
                || victoriasJugador2 >= VICTORIAS_PARA_GANAR
                || getRondasJugadas() >= MAX_RONDAS;
    }

    public String getGanador() {
        if (!hayGanador()) {
            return null;
        }
        return (victoriasJugador1 > victoriasJugador2) ? jugador1 : jugador2;
    }

    public String obtenerMarcador() {
        return jugador1 + " " + victoriasJugador1 + " - " + victoriasJugador2 + " " + jugador2;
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
