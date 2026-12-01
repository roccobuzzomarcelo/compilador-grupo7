package compilador;

/** Primer error del análisis sintáctico o de sus acciones semánticas: corta la compilación. */
public class ErrorSintactico extends Exception {

    public final int linea;

    public ErrorSintactico(int linea, String mensaje) {
        super(mensaje);
        this.linea = linea;
    }
}
