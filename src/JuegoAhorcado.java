public class JuegoAhorcado {

    private final String palabraSecreta;
    private final char[] progreso;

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
