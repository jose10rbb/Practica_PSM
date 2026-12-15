# Práctica PSM: Juego del Ahorcado (CMEPPS 2026/2027)

Repositorio individual de la práctica de medición del software con PSM, PSM-CID, Process Dashboard (PSP0) y GitHub.

- **Alumno:** José Antonio García Cadenas
- **Titulación:** Grado en Ingeniería Informática (ETSI, Universidad de Huelva)
- **Tecnología y herramientas:** Java SE, Process Dashboard (PSP0), Git y GitHub

## Funcionalidades implementadas

### Incremento 1 (v1.0 - partida contra el sistema)
- Selección aleatoria de una palabra desde un banco predefinido y visualización inicial mediante guiones bajos.
- Introducción interactiva de letras por consola con validación de una única letra y descubrimiento de todas sus posiciones en caso de acierto.
- Registro de errores hasta un máximo de 6 fallos y representación progresiva del ahorcado en arte ASCII.
- Detección automática del final de la partida mostrando el resultado de victoria o derrota y revelando la palabra secreta.

### Incremento 2 (v1.1 - competición 2 jugadores y mantenimiento)
- Menú principal para elegir entre partida individual contra el sistema (1 jugador) o competición de 2 jugadores al mejor de 5 rondas (gana el primero en conseguir 3 victorias).
- Alternancia automática de roles entre rondas (proponente y adivinador) con ocultación de la palabra secreta mediante `System.console().readPassword(...)` en terminal o limpieza de consola en entornos sin consola interactiva.
- Protección frente a letras repetidas: volver a introducir una letra ya probada (acertada o fallada) informa al jugador y no consume intento.
- Batería reproducible de pruebas de regresión sobre todas las funcionalidades de `v1.0` y verificación completa de `v1.1`.

## Enlaces de seguimiento

- **GitHub Project (Practica PSM 2026):** https://github.com/users/jose10rbb/projects/1
- **Milestones:** https://github.com/jose10rbb/Practica_PSM/milestones
- **Release v1.0:** https://github.com/jose10rbb/Practica_PSM/releases/tag/v1.0
- **Release v1.1:** https://github.com/jose10rbb/Practica_PSM/releases/tag/v1.1

## Estructura del proyecto

- `src/`: código fuente Java de la aplicación.
  - `BancoPalabras.java`: almacena el listado predefinido de palabras y devuelve una de forma aleatoria.
  - `DibujoAhorcado.java`: contiene los 7 estados ASCII progresivos de la horca (de 0 a 6 errores).
  - `JuegoAhorcado.java`: encapsula el estado de cada partida, el progreso de la palabra, el historial de letras probadas, los fallos y las condiciones de fin.
  - `PartidaDosJugadores.java`: gestiona los nombres de los jugadores, la alternancia de roles por ronda, la validación de palabras secretas y el marcador acumulado al mejor de 5.
  - `Main.java`: gestiona el menú inicial, la entrada oculta de palabra secreta, la lectura de letras y el desarrollo de cada modo de juego.
- `tests/`: pruebas de regresión y verificación funcional.
  - `PruebasRegresionV11.java`: batería con los 8 casos de prueba (`CP-01` a `CP-04` de regresión sobre `v1.0` y `CP-05` a `CP-08` sobre `v1.1`).
- `docs/`: documentación entregable de la práctica.
  - `E1_Plan_Medicion_PSM_JoseAntonioGarciaCadenas.pdf`: plan de medición PSM.
  - `E2_Informe_Intermedio_v1.0_JoseAntonioGarciaCadenas.pdf`: informe intermedio de la versión 1.0.
- `mediciones/`: respaldos reales de Process Dashboard y datos consolidados.
  - `v1.0/`: `backup_psp0_v1.0.zip` y `resumen_psp0_v1.0.csv` (Incremento 1).
  - `v1.1/`: `backup_psp0_v1.1.zip` y `resumen_psp0_v1.1.csv` (Incremento 2).
  - `datos_e3/`: archivo estructurado de métricas finales de ambos incrementos.
- `scripts/`: utilidades auxiliares del proyecto.
  - `contar_metricas.py`: script en Python para contar `SLOC` físicos (sin líneas en blanco ni comentarios), clases y métodos de `src/`.

## Requisitos, compilación, ejecución y pruebas

Es necesario tener instalado **Java SE (JDK)**. Desde la raíz del repositorio (`Practica_PSM/`):

Compilar y ejecutar el juego:

```bash
javac -encoding UTF-8 -d bin src/*.java
java -cp bin Main
```

Compilar y ejecutar la batería de regresión `v1.0` y verificación `v1.1`:

```bash
javac -encoding UTF-8 -cp bin -d bin tests/PruebasRegresionV11.java
java -cp bin PruebasRegresionV11
```

## Conteo de métricas estructurales y de tamaño

Para obtener el conteo reproducible de `SLOC`, número de clases y número de métodos de `src/` con Python 3:

```bash
python scripts/contar_metricas.py src
```
