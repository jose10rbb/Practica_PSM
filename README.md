# Práctica PSM — Juego del Ahorcado (CMEPPS 2026/2027)

Repositorio individual de la práctica de medición del software con **PSM**, **PSM-CID**, **Process Dashboard (PSP0)** y **GitHub**.

**Autor:** José Antonio García Cadenas

## Estructura del repositorio

- `src/` — Código fuente Java de la aplicación de consola (Incremento 1 `v1.0` e Incremento 2 `v1.1`).
- `docs/` — Plan de medición PSM (`E1`), informe intermedio (`E2`) e informe individual final (`E4`).
- `mediciones/` — Exportaciones de Process Dashboard (`v1.0/` y `v1.1/`) y archivo estructurado oficial (`datos_e3/`).
- `scripts/` — Script auxiliar para el conteo reproducible de `SLOC`, clases y métodos.

## Compilación y ejecución (Java SE)

Desde la raíz del repositorio:

```bash
javac -encoding UTF-8 -d bin src/*.java
java -cp bin Main
```

## Conteo de métricas estructurales y de tamaño

Para obtener `SLOC`, número de clases y número de métodos con el criterio fijado en el Plan de Medición:

```bash
python scripts/contar_metricas.py src
```
