package Proyecto4_Banco.exception;

public class ClienteYaExisteException extends RuntimeException {
    public ClienteYaExisteException() {
        super();
    }

    public ClienteYaExisteException(String mensaje) {
        super(mensaje);
    }
}
