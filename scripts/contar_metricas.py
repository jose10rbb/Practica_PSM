# -*- coding: utf-8 -*-
"""
Contador reproducible de tamaño físico (SLOC/NCLOC), clases y métodos en Java.
Criterio fijo definido en el Plan de Medición PSM (Sección 6.3):
  - SLOC: líneas físicas no vacías tras eliminar comentarios //, /* */ y Javadoc.
  - Clases: declaraciones class, interface, enum y record en src/.
  - Métodos: todos los métodos declarados y constructores explícitos.

Uso:
  python scripts/contar_metricas.py [directorio_src]
"""
import os
import re
import sys


CONTROL_KEYWORDS = {
    "if", "for", "while", "switch", "catch", "synchronized",
    "return", "new", "super", "this", "assert", "throw",
}


def strip_comments_and_strings(source: str) -> tuple[str, str]:
    """
    Devuelve dos versiones preservando los saltos de línea:
      1) no_comments: sin comentarios // ni /* */ (conserva los strings literales para SLOC).
      2) code_only: sin comentarios y con el contenido de strings/chars vaciado (para analizar estructura).
    """
    n = len(source)
    i = 0
    out_nc = []
    out_co = []

    while i < n:
        ch = source[i]
        nxt = source[i + 1] if i + 1 < n else ""

        # Comentario de línea //
        if ch == "/" and nxt == "/":
            i += 2
            while i < n and source[i] != "\n":
                i += 1
            continue

        # Comentario de bloque /* ... */ o Javadoc /** ... */
        if ch == "/" and nxt == "*":
            i += 2
            while i < n:
                if source[i] == "*" and i + 1 < n and source[i + 1] == "/":
                    i += 2
                    break
                if source[i] == "\n":
                    out_nc.append("\n")
                    out_co.append("\n")
                i += 1
            continue

        # Text block """..."""
        if source.startswith('"""', i):
            out_nc.append('"""')
            out_co.append('""')
            i += 3
            while i < n:
                if source.startswith('"""', i):
                    out_nc.append('"""')
                    i += 3
                    break
                c = source[i]
                out_nc.append(c)
                if c == "\n":
                    out_co.append("\n")
                i += 1
            continue

        # Literal de cadena "..." o carácter '...'
        if ch in ('"', "'"):
            quote = ch
            out_nc.append(quote)
            out_co.append(quote)
            i += 1
            while i < n:
                c = source[i]
                out_nc.append(c)
                if c == "\n":
                    out_co.append("\n")
                if c == "\\" and i + 1 < n:
                    i += 1
                    out_nc.append(source[i])
                    i += 1
                    continue
                if c == quote:
                    i += 1
                    break
                i += 1
            out_co.append(quote)
            continue

        out_nc.append(ch)
        out_co.append(ch)
        i += 1

    return "".join(out_nc), "".join(out_co)


def count_java_file(path: str) -> tuple[int, int, int]:
    with open(path, "r", encoding="utf-8") as f:
        source = f.read()

    no_comments, code_only = strip_comments_and_strings(source)

    # SLOC: líneas físicas no vacías tras eliminar comentarios
    sloc = sum(1 for line in no_comments.splitlines() if line.strip())

    # Clases y métodos mediante seguimiento de llaves en el cuerpo de cada tipo
    type_decl_re = re.compile(r"(?<!\.)\b(class|interface|enum|record)\s+[A-Za-z_][A-Za-z0-9_]*\b")
    method_sig_re = re.compile(r"([A-Za-z_][A-Za-z0-9_]*)\s*\([^;{}]*\)\s*(?:throws\s+[A-Za-z0-9_$.<>,\s]+)?$")

    n_classes = 0
    n_methods = 0
    scope_stack: list[str] = []
    stmt_buf: list[str] = []
    pending_type = False

    # Eliminar anotaciones de una línea o con argumentos simples en la cabecera acumulada
    i = 0
    n = len(code_only)
    while i < n:
        ch = code_only[i]

        if ch == "{":
            stmt = "".join(stmt_buf).strip()
            stmt_buf.clear()

            if type_decl_re.search(stmt):
                n_classes += 1
                scope_stack.append("TYPE")
            else:
                if scope_stack and scope_stack[-1] == "TYPE":
                    # Descartar inicializadores de campo (=) o bloques static{}
                    head = stmt.split("\n")[-1].strip() if "=" in stmt else stmt
                    if "=" not in stmt:
                        # Limpiar anotaciones al inicio si las hay
                        cleaned = re.sub(r"@[A-Za-z_][A-Za-z0-9_.]*(?:\([^)]*\))?", " ", stmt).strip()
                        m = method_sig_re.search(cleaned)
                        if m and m.group(1) not in CONTROL_KEYWORDS:
                            n_methods += 1
                scope_stack.append("BLOCK")
            pending_type = False

        elif ch == "}":
            stmt_buf.clear()
            if scope_stack:
                scope_stack.pop()

        elif ch == ";":
            stmt = "".join(stmt_buf).strip()
            stmt_buf.clear()
            if scope_stack and scope_stack[-1] == "TYPE" and "=" not in stmt:
                cleaned = re.sub(r"@[A-Za-z_][A-Za-z0-9_.]*(?:\([^)]*\))?", " ", stmt).strip()
                m = method_sig_re.search(cleaned)
                if m and m.group(1) not in CONTROL_KEYWORDS:
                    # Método abstracto o de interfaz
                    if re.search(r"\b(abstract|default|native)\b", cleaned) or not cleaned.startswith("new "):
                        # Evitar llamadas sueltas (no existen a nivel de cuerpo de clase sin '=')
                        n_methods += 1

        else:
            # Ignorar líneas de package/import fuera de clases
            stmt_buf.append(ch)

        i += 1

    return sloc, n_classes, n_methods


def main() -> int:
    target_dir = sys.argv[1] if len(sys.argv) > 1 else "src"
    if not os.path.isdir(target_dir):
        print(f"Error: no existe el directorio '{target_dir}'.", file=sys.stderr)
        return 1

    java_files = []
    for root, _, files in os.walk(target_dir):
        for fname in sorted(files):
            if fname.endswith(".java"):
                java_files.append(os.path.join(root, fname))

    if not java_files:
        print(f"No hay archivos .java en '{target_dir}'.")
        print("Totales -> SLOC: 0 | Clases: 0 | Métodos: 0")
        return 0

    tot_sloc = 0
    tot_cls = 0
    tot_met = 0
    rows = []
    for fpath in java_files:
        rel = os.path.relpath(fpath, target_dir)
        sloc, cls, met = count_java_file(fpath)
        tot_sloc += sloc
        tot_cls += cls
        tot_met += met
        rows.append((rel, sloc, cls, met))

    w_name = max(len("Archivo"), *(len(r[0]) for r in rows))
    header = f"{'Archivo':<{w_name}} | {'SLOC':>6} | {'Clases':>6} | {'Métodos':>7}"
    sep = "-" * len(header)
    print(header)
    print(sep)
    for rel, sloc, cls, met in rows:
        print(f"{rel:<{w_name}} | {sloc:>6} | {cls:>6} | {met:>7}")
    print(sep)
    print(f"{'TOTAL':<{w_name}} | {tot_sloc:>6} | {tot_cls:>6} | {tot_met:>7}")

    met_por_clase = (tot_met / tot_cls) if tot_cls else 0.0
    loc_por_met = (tot_sloc / tot_met) if tot_met else 0.0
    print(f"Ratios -> Métodos/Clase: {met_por_clase:.2f} | SLOC/Método: {loc_por_met:.2f}")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
