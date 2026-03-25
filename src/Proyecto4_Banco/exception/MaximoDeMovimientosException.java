package Proyecto4_Banco.exception;

public class MaximoDeMovimientosException extends RuntimeException {
    public MaximoDeMovimientosException() {
        super();
    }

    public MaximoDeMovimientosException(String mensaje) {
        super(mensaje);
    }
}
