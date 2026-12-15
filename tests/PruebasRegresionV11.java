import java.util.HashSet;
import java.util.Set;

public class PruebasRegresionV11 {

    public static void main(String[] args) {
        int pasadas = 0;

        cp01BancoEInicializacion();
        pasadas++;
        cp02MultiplesAparicionesYVictoria();
        pasadas++;
        cp03SeisFallosDibujoYDerrota();
        pasadas++;
        cp04ValidacionConstructorYLetrasProbadas();
        pasadas++;
        cp05NoPenalizarLetrasRepetidas();
        pasadas++;
        cp06AlternanciaRolesYPalabraSecreta();
        pasadas++;
        cp07CompeticionMejorDeCincoRapida();
        pasadas++;
        cp08CompeticionCincoRondasYNombresIguales();
        pasadas++;

        System.out.println();
        System.out.println("Resumen regresion y verificacion v1.1: " + pasadas + "/8 pruebas superadas (0 regresiones).");
    }

    private static void cp01BancoEInicializacion() {
        BancoPalabras banco = new BancoPalabras();
        assertTrue(banco.getTotalPalabras() == 18, "El banco debe tener 18 palabras");
        String palabra = banco.obtenerPalabraAleatoria();
        assertTrue(palabra != null && !palabra.trim().isEmpty(), "La palabra aleatoria no puede ser vacia");

        JuegoAhorcado juego = new JuegoAhorcado("CALIDAD");
        assertTrue(juego.getLongitudPalabra() == 7, "Longitud esperada 7");
        assertTrue(juego.getIntentosFallidos() == 0, "Errores iniciales deben ser 0");
        assertTrue(juego.getIntentosRestantes() == 6, "Intentos restantes iniciales 6");
        assertTrue(juego.obtenerPalabraOculta().equals("_ _ _ _ _ _ _"), "Guiones iniciales");
        assertTrue(!juego.estaTerminado(), "Partida recien creada no esta terminada");
        System.out.println("CP-01 OK: BancoPalabras e inicializacion v1.0 correctos.");
    }

    private static void cp02MultiplesAparicionesYVictoria() {
        JuegoAhorcado j1 = new JuegoAhorcado("ALGORITMO");
        assertTrue(j1.probarLetra('o'), "Acierto de 'o' en ALGORITMO");
        assertTrue(j1.obtenerPalabraOculta().equals("_ _ _ O _ _ _ _ O"), "Debe revelar ambas O");

        JuegoAhorcado j2 = new JuegoAhorcado("HERENCIA");
        assertTrue(j2.probarLetra('e'), "Acierto de 'e' en HERENCIA");
        assertTrue(j2.obtenerPalabraOculta().equals("_ E _ E _ _ _ _"), "Debe revelar ambas E");

        char[] resto = {'h', 'r', 'n', 'c', 'i', 'a'};
        for (char c : resto) {
            assertTrue(j2.probarLetra(c), "Acierto esperado: " + c);
        }
        assertTrue(j2.estaGanado(), "Debe estar ganado");
        assertTrue(!j2.estaPerdido(), "No debe estar perdido");
        assertTrue(j2.estaTerminado(), "Debe estar terminado");
        assertTrue(!j2.probarLetra('z'), "Bloqueo de jugadas tras ganar");
        assertTrue(j2.getIntentosFallidos() == 0, "Errores se mantienen en 0 tras ganar");
        System.out.println("CP-02 OK: Multiples apariciones, victoria y bloqueo final v1.0 correctos.");
    }

    private static void cp03SeisFallosDibujoYDerrota() {
        assertTrue(DibujoAhorcado.getMaxErrores() == 6, "Maximo de errores en DibujoAhorcado debe ser 6");
        Set<String> dibujos = new HashSet<>();
        for (int i = 0; i <= 6; i++) {
            String d = DibujoAhorcado.obtenerDibujo(i);
            assertTrue(d != null && !d.isEmpty(), "Dibujo valido para estado " + i);
            dibujos.add(d);
        }
        assertTrue(dibujos.size() == 7, "Deben existir 7 estados ASCII distintos");
        assertTrue(DibujoAhorcado.obtenerDibujo(-1).equals(DibujoAhorcado.obtenerDibujo(0)), "Acotacion inferior");
        assertTrue(DibujoAhorcado.obtenerDibujo(10).equals(DibujoAhorcado.obtenerDibujo(6)), "Acotacion superior");

        JuegoAhorcado juego = new JuegoAhorcado("JAVA");
        char[] fallos = {'b', 'c', 'd', 'e', 'f'};
        for (int i = 0; i < fallos.length; i++) {
            assertTrue(!juego.probarLetra(fallos[i]), "Fallo esperado");
            assertTrue(juego.getIntentosFallidos() == i + 1, "Contador de fallos");
            assertTrue(!juego.estaTerminado(), "No termina antes del 6o fallo");
        }
        assertTrue(!juego.probarLetra('g'), "6o fallo debe perder");
        assertTrue(juego.haAgotadoIntentos(), "Intentos agotados");
        assertTrue(juego.estaPerdido(), "Estado de derrota");
        assertTrue(!juego.estaGanado(), "No debe figurar como ganado");
        assertTrue(juego.estaTerminado(), "Partida terminada");
        assertTrue(!juego.probarLetra('j'), "Bloqueo tras perder");
        assertTrue(juego.obtenerPalabraOculta().equals("_ _ _ _"), "Progreso intacto tras derrota");
        System.out.println("CP-03 OK: 6 fallos maximos, dibujo progresivo y derrota v1.0 correctos.");
    }

    private static void cp04ValidacionConstructorYLetrasProbadas() {
        boolean lanzoNulo = false;
        try {
            new JuegoAhorcado(null);
        } catch (IllegalArgumentException e) {
            lanzoNulo = true;
        }
        assertTrue(lanzoNulo, "Debe lanzar excepcion con palabra null");

        boolean lanzoVacio = false;
        try {
            new JuegoAhorcado("   ");
        } catch (IllegalArgumentException e) {
            lanzoVacio = true;
        }
        assertTrue(lanzoVacio, "Debe lanzar excepcion con palabra vacia");

        JuegoAhorcado juego = new JuegoAhorcado("SOL");
        assertTrue(juego.obtenerLetrasProbadas().equals("(ninguna)"), "Inicial sin letras probadas");
        juego.probarLetra('s');
        juego.probarLetra('z');
        assertTrue(juego.obtenerLetrasProbadas().equals("S, Z"), "Orden de letras probadas");
        System.out.println("CP-04 OK: Validacion de palabra y registro de letras v1.0 correctos.");
    }

    private static void cp05NoPenalizarLetrasRepetidas() {
        JuegoAhorcado juego = new JuegoAhorcado("JAVA");
        assertTrue(juego.probarLetra('a'), "Acierto 'a'");
        assertTrue(juego.yaProbada('a') && juego.yaProbada('A'), "yaProbada sin distinguir mayuscula");
        assertTrue(!juego.probarLetra('a') && !juego.probarLetra('A'), "Repetir acierto no altera");
        assertTrue(juego.getIntentosFallidos() == 0, "0 errores tras repetir acierto");

        assertTrue(!juego.probarLetra('z'), "Primer fallo 'z'");
        assertTrue(juego.getIntentosFallidos() == 1, "1 fallo");
        for (int i = 0; i < 5; i++) {
            assertTrue(!juego.probarLetra(i % 2 == 0 ? 'z' : 'Z'), "Repetir 'z' no consume");
        }
        assertTrue(juego.getIntentosFallidos() == 1, "Sigue con 1 fallo");
        assertTrue(juego.getIntentosRestantes() == 5, "Siguen 5 restantes");
        assertTrue(!juego.estaTerminado(), "No termina por repetir fallos");
        System.out.println("CP-05 OK: Repeticion de letras sin consumo de intentos (v1.1) correcto.");
    }

    private static void cp06AlternanciaRolesYPalabraSecreta() {
        PartidaDosJugadores p = new PartidaDosJugadores("Ana", "Luis");
        String[][] roles = {
            {"Ana", "Luis"},
            {"Luis", "Ana"},
            {"Ana", "Luis"},
            {"Luis", "Ana"},
            {"Ana", "Luis"}
        };
        for (int r = 1; r <= 5; r++) {
            assertTrue(p.getRondaActual() == r, "Ronda esperada " + r);
            assertTrue(p.getProponenteActual().equals(roles[r - 1][0]), "Proponente ronda " + r);
            assertTrue(p.getAdivinadorActual().equals(roles[r - 1][1]), "Adivinador ronda " + r);
            p.avanzarRonda();
        }

        assertTrue(PartidaDosJugadores.esPalabraValida("PROCESO"), "Palabra valida");
        assertTrue(!PartidaDosJugadores.esPalabraValida("A"), "Palabra de 1 letra invalida");
        assertTrue(!PartidaDosJugadores.esPalabraValida("AB12"), "Palabra con numeros invalida");
        assertTrue(!PartidaDosJugadores.esPalabraValida("DOS PALABRAS"), "Palabra con espacio invalida");
        System.out.println("CP-06 OK: Alternancia de roles y validacion de palabra secreta (v1.1) correctos.");
    }

    private static void cp07CompeticionMejorDeCincoRapida() {
        PartidaDosJugadores p = new PartidaDosJugadores("Ana", "Luis");
        assertTrue("Luis".equals(p.registrarResultadoRonda(true)), "R1 gana Luis");
        assertTrue("Luis".equals(p.registrarResultadoRonda(false)), "R2 gana Luis como proponente");
        assertTrue(!p.hayGanador(), "No termina en 0-2");
        assertTrue("Luis".equals(p.registrarResultadoRonda(true)), "R3 gana Luis");
        assertTrue(p.hayGanador(), "Termina al llegar a 3 victorias");
        assertTrue("Luis".equals(p.getGanador()), "Ganador Luis");
        assertTrue(p.getRondasJugadas() == 3, "Corte anticipado en 3 rondas");
        assertTrue(p.registrarResultadoRonda(true) == null, "No acepta mas rondas al finalizar");
        System.out.println("CP-07 OK: Victoria anticipada 3-0 al mejor de 5 (v1.1) correcta.");
    }

    private static void cp08CompeticionCincoRondasYNombresIguales() {
        PartidaDosJugadores p = new PartidaDosJugadores("Carlos", "Elena");
        p.registrarResultadoRonda(true);  // 0-1 Elena
        p.registrarResultadoRonda(true);  // 1-1 Carlos
        p.registrarResultadoRonda(true);  // 1-2 Elena
        p.registrarResultadoRonda(true);  // 2-2 Carlos
        assertTrue(!p.hayGanador() && p.getRondaActual() == 5, "Llega a 5a ronda empatado 2-2");
        String g5 = p.registrarResultadoRonda(false); // R5 propone Carlos, falla Elena -> 3-2
        assertTrue("Carlos".equals(g5), "R5 para Carlos");
        assertTrue(p.hayGanador() && "Carlos".equals(p.getGanador()), "Carlos gana 3-2");
        assertTrue(p.getRondasJugadas() == 5, "5 rondas jugadas");

        PartidaDosJugadores eq = new PartidaDosJugadores("Alex", "Alex");
        eq.registrarResultadoRonda(true);
        eq.registrarResultadoRonda(true);
        assertTrue(eq.getVictoriasJugador1() == 1 && eq.getVictoriasJugador2() == 1,
                "Desambiguacion por rol con nombres iguales");
        System.out.println("CP-08 OK: Competicion completa a 5 rondas 3-2 y caso borde (v1.1) correctos.");
    }

    private static void assertTrue(boolean cond, String msg) {
        if (!cond) {
            throw new AssertionError("Fallo de regresion/prueba: " + msg);
        }
    }
}
