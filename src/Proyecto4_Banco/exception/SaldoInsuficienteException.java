package Proyecto4_Banco.exception;

public class SaldoInsuficienteException extends RuntimeException {

    public SaldoInsuficienteException() {
        super();
    }

    public SaldoInsuficienteException(String mensaje) {
        super(mensaje);
    }
}
