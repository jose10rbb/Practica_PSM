# Práctica PSM: Juego del Ahorcado (CMEPPS 2026/2027)

Repositorio individual de la práctica de medición del software con PSM, PSM-CID, Process Dashboard (PSP0) y GitHub.

- **Alumno:** José Antonio García Cadenas
- **Titulación:** Grado en Ingeniería Informática (ETSI, Universidad de Huelva)
- **Tecnología y herramientas:** Java SE, Process Dashboard (PSP0), Git y GitHub

## Descripción y versión actual (v1.0)

Aplicación de consola en Java SE que implementa el juego del ahorcado. En este primer incremento (**v1.0**, juego individual contra el sistema) se han implementado las siguientes funcionalidades:

- Selección aleatoria de una palabra desde un banco predefinido y visualización inicial mediante guiones bajos.
- Introducción interactiva de letras por consola con validación de una única letra y descubrimiento de todas sus posiciones en caso de acierto.
- Registro de errores hasta un máximo de 6 fallos y representación progresiva del ahorcado en arte ASCII.
- Detección automática del final de la partida mostrando el resultado de victoria o derrota y revelando la palabra secreta.

En el próximo incremento (**v1.1**) se añadirá el modo competición entre dos jugadores al mejor de 5 partidas, el control de letras repetidas y la verificación de regresión sobre la `v1.0`.

## Enlaces de seguimiento

- **GitHub Project (Practica PSM 2026):** https://github.com/users/jose10rbb/projects/1
- **Milestones:** https://github.com/jose10rbb/Practica_PSM/milestones
- **Release v1.0:** https://github.com/jose10rbb/Practica_PSM/releases/tag/v1.0

## Estructura del proyecto

- `src/`: código fuente Java de la aplicación.
  - `BancoPalabras.java`: almacena el listado predefinido de palabras y devuelve una de forma aleatoria.
  - `DibujoAhorcado.java`: contiene los 7 estados ASCII progresivos de la horca (de 0 a 6 errores).
  - `JuegoAhorcado.java`: encapsula el estado de la partida, el progreso de la palabra, las letras probadas, los fallos y las condiciones de fin.
  - `Main.java`: gestiona la entrada y salida por consola y el bucle principal del juego.
- `docs/`: documentación entregable de la práctica.
  - `E1_Plan_Medicion_PSM_JoseAntonioGarciaCadenas.pdf`: plan de medición PSM.
  - `E2_Informe_Intermedio_v1.0_JoseAntonioGarciaCadenas.pdf`: informe intermedio de la versión 1.0.
- `mediciones/v1.0/`: registros reales de Process Dashboard para el Incremento 1.
  - `backup_psp0_v1.0.zip`: respaldo completo exportado desde Process Dashboard (`PSP0`).
  - `resumen_psp0_v1.0.csv`: resumen tabular de tiempos por fase y desviación respecto a la estimación.
- `scripts/`: utilidades auxiliares del proyecto.
  - `contar_metricas.py`: script en Python para contar `SLOC` físicos (sin líneas en blanco ni comentarios), clases y métodos de `src/`.

## Requisitos, compilación y ejecución

Es necesario tener instalado **Java SE (JDK)**. Desde la raíz del repositorio (`Practica_PSM/`), ejecuta:

```bash
javac -encoding UTF-8 -d bin src/*.java
java -cp bin Main
```

Durante la partida, introduce una única letra en cada turno y pulsa Enter (puedes introducir `0` en cualquier momento para salir antes de terminar).

## Conteo de métricas estructurales y de tamaño

Para obtener el conteo reproducible de `SLOC`, número de clases y número de métodos con Python 3:

```bash
python scripts/contar_metricas.py src
```
