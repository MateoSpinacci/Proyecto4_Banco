package Proyecto4_Banco.model;

import Proyecto4_Banco.exception.MaximoDeCuentasException;

public class Cliente {
    private final String nombre;
    private final String apellido;
    private final int DNI;
    private final Cuenta[] cuentas = new Cuenta[5];
    private int cantidadCuentas;

    public Cliente(String nombre, String apellido, int DNI) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.DNI = DNI;
    }

    public void agregarCuenta(Cuenta cuenta) {
        if (cuentas.length == cantidadCuentas) {
            throw new MaximoDeCuentasException("Haz alcanzado el máximo de cuentas permitidas.");
        } else {
            for (int i=0; i<cuentas.length; i++) {
                if (cuentas[i] == null) {
                    cuentas[i] = cuenta;
                    cantidadCuentas++;
                    System.out.println("Cuenta agregada exitosamente!\nNúmero de Cuenta: " + cuentas[i].getCuentaNum());
                    break;
                }
            }
        }
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public int getDNI() {
        return DNI;
    }

    public Cuenta[] getCuentas() {
        return cuentas;
    }

    public int getCantidadCuentas() {
        return cantidadCuentas;
    }
}