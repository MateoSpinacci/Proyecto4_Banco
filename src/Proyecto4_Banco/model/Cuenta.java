package Proyecto4_Banco.model;

import Proyecto4_Banco.exception.MaximoDeMovimientosException;

public abstract class Cuenta {
    private static int ultimoNum = 1000;
    protected double saldo;
    private final int cuentaNum;
    private final Movimiento[] movimientos = new Movimiento[100];

    public Cuenta() {
        this.cuentaNum = ultimoNum++;
    }

    protected void registrarMovimiento(String tipo, double monto) {
        for (int i=0; i<movimientos.length; i++) {
            if (movimientos[i] == null) {
                movimientos[i] =  new Movimiento(tipo, monto);
                break;
            }
            if (i == movimientos.length - 1) {
                throw new MaximoDeMovimientosException();
            }
        }
    }

    public void getHistorial() {
        for (int i=0; i<movimientos.length; i++) {
            if (movimientos[i] != null) {
                System.out.println("Movimiento " + i+1 + ": " +  movimientos[i].getTipo() + "-" + movimientos[i].getMonto());
            }
        }
    }

    public abstract void depositar(double monto);

    public abstract void extraer(double monto);

    public double getSaldo() {
        return saldo;
    }

    public int  getCuentaNum() {
        return cuentaNum;
    }
}
