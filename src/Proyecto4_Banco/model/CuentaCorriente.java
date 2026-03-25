package Proyecto4_Banco.model;

import Proyecto4_Banco.exception.SaldoInsuficienteException;

public class CuentaCorriente extends Cuenta {
    private final double limiteDescubierto;

    public CuentaCorriente(double limiteDescubierto) {
        super();
        this.limiteDescubierto = limiteDescubierto;
    }

    @Override
    public void depositar(double monto) {
        if (monto>0) {
            this.saldo += monto;
            this.registrarMovimiento("DEPOSITO", monto);
        }  else {
            System.out.println("Monto negativo");
        }
    }

    @Override
    public void extraer(double monto) {
        if (monto > this.saldo + this.limiteDescubierto) {
            throw new SaldoInsuficienteException("Saldo Insuficiente");
        } else {
            this.saldo -= monto;
            this.registrarMovimiento("EXTRACCIÓN", monto);
        }
    }

    public double getLimiteDescubierto() {
        return limiteDescubierto;
    }

}
