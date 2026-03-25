package Proyecto4_Banco.exception;

public class MaximoDeCuentasException extends RuntimeException {

    public MaximoDeCuentasException() {
        super();
    }

    public MaximoDeCuentasException(String mensaje) {
        super(mensaje);
    }

}
