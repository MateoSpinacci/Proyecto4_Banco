package Proyecto4_Banco.exception;

public class CuentaNoEncontradaException extends RuntimeException {
    public CuentaNoEncontradaException() {
        super();
    }

    public CuentaNoEncontradaException(String mensaje) {
        super(mensaje);
    }
}
