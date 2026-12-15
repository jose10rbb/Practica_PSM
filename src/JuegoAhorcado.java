import java.util.LinkedHashSet;
import java.util.Set;

public class JuegoAhorcado {

    public static final int MAX_INTENTOS = 6;

    private final String palabraSecreta;
    private final char[] progreso;
    private final Set<Character> letrasProbadas;
    private int intentosFallidos;

    public JuegoAhorcado(String palabraSecreta) {
        if (palabraSecreta == null || palabraSecreta.trim().isEmpty()) {
            throw new IllegalArgumentException("La palabra secreta no puede estar vacia.");
        }
        this.palabraSecreta = palabraSecreta.trim().toUpperCase();
        this.progreso = new char[this.palabraSecreta.length()];
        for (int i = 0; i < this.palabraSecreta.length(); i++) {
            char c = this.palabraSecreta.charAt(i);
            this.progreso[i] = (c == ' ') ? ' ' : '_';
        }
        this.letrasProbadas = new LinkedHashSet<>();
        this.intentosFallidos = 0;
    }

    public boolean yaProbada(char letra) {
        return letrasProbadas.contains(Character.toUpperCase(letra));
    }

    public boolean probarLetra(char letra) {
        if (estaTerminado()) {
            return false;
        }
        char letraMayus = Character.toUpperCase(letra);
        if (letrasProbadas.contains(letraMayus)) {
            return false;
        }
        letrasProbadas.add(letraMayus);

        boolean acierto = false;
        for (int i = 0; i < palabraSecreta.length(); i++) {
            if (palabraSecreta.charAt(i) == letraMayus) {
                progreso[i] = letraMayus;
                acierto = true;
            }
        }
        if (!acierto) {
            intentosFallidos++;
        }
        return acierto;
    }

    public int getIntentosFallidos() {
        return intentosFallidos;
    }

    public int getIntentosRestantes() {
        return Math.max(0, MAX_INTENTOS - intentosFallidos);
    }

    public int getMaxIntentos() {
        return MAX_INTENTOS;
    }

    public boolean haAgotadoIntentos() {
        return intentosFallidos >= MAX_INTENTOS;
    }

    public boolean estaPalabraCompleta() {
        for (char c : progreso) {
            if (c == '_') {
                return false;
            }
        }
        return true;
    }

    public boolean estaGanado() {
        return estaPalabraCompleta() && !haAgotadoIntentos();
    }

    public boolean estaPerdido() {
        return haAgotadoIntentos() && !estaPalabraCompleta();
    }

    public boolean estaTerminado() {
        return estaGanado() || estaPerdido();
    }

    public String obtenerLetrasProbadas() {
        if (letrasProbadas.isEmpty()) {
            return "(ninguna)";
        }
        StringBuilder sb = new StringBuilder();
        for (char c : letrasProbadas) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(c);
        }
        return sb.toString();
    }

    public String obtenerPalabraOculta() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < progreso.length; i++) {
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(progreso[i]);
        }
        return sb.toString();
    }

    public String getPalabraSecreta() {
        return palabraSecreta;
    }

    public int getLongitudPalabra() {
        return palabraSecreta.length();
    }
}
