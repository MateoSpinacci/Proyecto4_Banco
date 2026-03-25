package Proyecto4_Banco.service;

import Proyecto4_Banco.exception.ClienteYaExisteException;
import Proyecto4_Banco.exception.CuentaNoEncontradaException;
import Proyecto4_Banco.model.CajaDeAhorro;
import Proyecto4_Banco.model.Cliente;
import Proyecto4_Banco.model.Cuenta;
import Proyecto4_Banco.model.CuentaCorriente;

import java.util.InputMismatchException;
import java.util.Scanner;

public class BancoService {
    Scanner sc = new Scanner(System.in);
    public Cuenta buscarCuenta(Cuenta[] cuentas, int numero) {
        for (Cuenta c : cuentas) {
            if (c != null && c.getCuentaNum() == numero) {
                return c;
            }
        }
        return null;
    }

    public Cliente crearUsuario(Cliente[] clientes) {
        System.out.println("Ingrese su nombre: ");
        String nombre = sc.next();
        System.out.println("Ingrese su apellido: ");
        String apellido = sc.next();
        System.out.println("Ingrese su DNI: ");
        try {
            int dni = sc.nextInt();
            for (Cliente cliente : clientes) {
                if (cliente != null && cliente.getDNI() == dni){
                    throw new ClienteYaExisteException("Este DNI ya está asociado a un cliente del sistema");
                }
            }
            return new Cliente(nombre, apellido, dni);
        } catch (InputMismatchException e) {
            sc.next();
            System.out.println("Ingrese números");
            return null;
        }
    }

    public void crearCuenta(Cliente clienteActual) {
        int tipoCuenta;
        System.out.println("Seleccione el tipo de cuenta deseada: ");
        System.out.println("1. Cuenta Corriente");
        System.out.println("2. Caja De Ahorro");
        System.out.println("Opción: ");
        try {
            tipoCuenta = sc.nextInt();
            switch (tipoCuenta) {
                case 1:
                    System.out.println("Ingrese el límite descubierto: ");
                    int limiteDescubierto = sc.nextInt();
                    clienteActual.agregarCuenta(new CuentaCorriente(limiteDescubierto));
                    break;
                case 2:
                    clienteActual.agregarCuenta(new CajaDeAhorro());
                    break;
                default:
                    System.out.println("Opción invalida");
                    break;
            }
        } catch (InputMismatchException e) {
            sc.next();
            System.out.println("Ingrese números");
        }

    }

    public void consultarSaldo(Cliente clienteActual) {
        System.out.println("Ingrese número de cuenta para consultar saldo: ");
        try {
            int numCuenta = sc.nextInt();
            Cuenta cuentaSaldo = this.buscarCuenta(clienteActual.getCuentas(), numCuenta);
            if (cuentaSaldo != null) {
                System.out.println("Saldo de la cuenta " + numCuenta + " es: " + cuentaSaldo.getSaldo());
            } else {
                throw new CuentaNoEncontradaException("No se encontró la cuenta");
            }
        } catch (InputMismatchException e) {
            sc.next();
            System.out.println("Ingrese números");
        }

    }

    public void transferir(Cliente clienteActual, Cliente[] clientes) {
        Cuenta encontre = null;
        System.out.println("Ingrese la cuenta desde la que transferís: ");
        try {
            int cuentaDesde = sc.nextInt();
            Cuenta desde = this.buscarCuenta(clienteActual.getCuentas(), cuentaDesde);
            if (desde == null) {
                throw new CuentaNoEncontradaException("No se encontró la cuenta origen");
            }
            System.out.println("Ingresa cuenta a donde transferís: ");
            int cuentaDestino = sc.nextInt();
            for (Cliente cliente : clientes) {
                encontre = this.buscarCuenta(cliente.getCuentas(), cuentaDestino);
                if (encontre != null) {
                    break;
                }
            }
            if (encontre == null) {
                throw new CuentaNoEncontradaException("No se encontró la cuenta destino");
            }

            System.out.println("Ingrese el monto a transferir: ");
            double monto = sc.nextDouble();

            this.extraer(desde, monto);
            this.depositar(encontre, monto);
            System.out.println("Transferencia exitosa");
        } catch (InputMismatchException e) {
            sc.next();
            System.out.println("Ingrese números");
        }
    }

    public void depositar(Cuenta cuentaDeposito, double monto) {
        if (cuentaDeposito != null) {
            cuentaDeposito.depositar(monto);
        } else {
            throw new CuentaNoEncontradaException("No se encontró la cuenta");
        }
    }

    public void extraer(Cuenta cuentaExtraer, double monto) {
        if (cuentaExtraer != null) {
            cuentaExtraer.extraer(monto);
        } else {
            throw new CuentaNoEncontradaException("No se encontró la cuenta");
        }
    }

    public void getHistorial(Cliente clienteActual) {
        System.out.println("Ingrese la cuenta de la que quiere consultar el historial: ");
        try {
            int numHistorial = sc.nextInt();
            Cuenta cuentaHistorial = this.buscarCuenta(clienteActual.getCuentas(), numHistorial);
            if (cuentaHistorial != null) {
                cuentaHistorial.getHistorial();
            } else {
                throw new CuentaNoEncontradaException("No se encontró la cuenta");
            }
        } catch (InputMismatchException e) {
            sc.next();
            System.out.println("Ingrese números");
        }
    }
}
