package Proyecto4_Banco.model;

public class Movimiento {
    private final String tipo;
    private final double monto;

    public Movimiento(String tipo, double monto) {
        this.tipo = tipo;
        this.monto = monto;
    }
    public String getTipo() {
        return tipo;
    }

    public double getMonto() {
        return monto;
    }
}
