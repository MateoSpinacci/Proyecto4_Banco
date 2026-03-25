package Proyecto4_Banco.app;

import Proyecto4_Banco.model.Cliente;
import Proyecto4_Banco.model.Cuenta;
import Proyecto4_Banco.service.BancoService;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Runner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 1;
        int contador = 0;
        Cliente[] clientes =  new Cliente[10];
        BancoService service = new BancoService();
        Cliente clienteActual = null;
        do {
            System.out.println("\n--- MENÚ BANCO ---");
            System.out.println("1. Iniciar Sesión");
            System.out.println("2. Cerrar Sesión");
            System.out.println("3. Registrar Cliente");
            System.out.println("4. Crear cuenta");
            System.out.println("5. Depositar dinero");
            System.out.println("6. Retirar dinero");
            System.out.println("7. Ver saldo");
            System.out.println("8. Transferir");
            System.out.println("9. Historial de Transacciones");
            System.out.println("0. Salir\n");
            System.out.println("Opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    if (clienteActual == null) {
                        System.out.println("Ingrese su DNI para iniciar sesión: ");
                        int validarDNI = sc.nextInt();
                        for (Cliente cliente : clientes) {
                            if (cliente != null && cliente.getDNI() == validarDNI) {
                                clienteActual = cliente;
                                System.out.println("Sesión Iniciada");
                                break;
                            }
                        }
                        if (clienteActual == null) {
                            System.out.println("El DNI " + validarDNI + " no está asociado a ninguna cuenta del sistema.");
                        }
                    } else {
                        System.out.println("Ya tienes una sesión iniciada. DNI: " + clienteActual.getDNI());
                    }
                    break;
                case 2:
                    if (clienteActual != null) {
                        clienteActual = null;
                        System.out.println("Sesión Cerrada");
                    } else {
                        System.out.println("No tienes una sesión iniciada.");
                    }
                    break;
                case 3:
                    if (clienteActual == null) {
                        if (contador < clientes.length) {
                            Cliente nuevo = service.crearUsuario(clientes);
                            if (nuevo != null) {
                                clientes[contador++] = nuevo;
                                clienteActual = nuevo;
                            }
                        } else {
                            System.out.println("Número de clientes máximo alcanzado... Disculpe las molestias");
                        }
                    } else {
                        System.out.println("Para registrar un cliente no debe tener una sesión abierta");
                    }
                    break;
                case 4:
                    if (clienteActual != null) {
                        service.crearCuenta(clienteActual);
                    } else {
                        System.out.println("Debes iniciar sesión para crear una cuenta");
                    }
                    break;
                case 5:
                    if (clienteActual != null) {
                        System.out.println("Ingrese número de cuenta al que desea depositar: ");
                        try {
                            int numCuenta = sc.nextInt();
                            Cuenta cuentaDeposito = service.buscarCuenta(clienteActual.getCuentas(), numCuenta);
                            System.out.println("Ingrese la cantidad a depositar: ");
                            double monto = sc.nextDouble();
                            service.depositar(cuentaDeposito, monto);
                            System.out.println("Deposito realizado con éxito");
                        } catch (Exception e) {
                            sc.next();
                            System.out.println("Ingrese números");
                        }
                    } else {
                        System.out.println("Debes iniciar sesión para depositar dinero");
                    }
                    break;
                case 6:
                    if (clienteActual != null) {
                        System.out.println("Ingrese número de cuenta donde extraer: ");
                        try {
                            int numCuenta = sc.nextInt();
                            Cuenta cuentaExtraer = service.buscarCuenta(clienteActual.getCuentas(), numCuenta);
                            System.out.println("Ingrese la cantidad a extraer: ");
                            double monto = sc.nextDouble();
                            service.extraer(cuentaExtraer, monto);
                            System.out.println("Extracción realizada con éxito");
                        } catch (InputMismatchException e) {
                            sc.next();
                            System.out.println("Ingrese números");
                        }
                    } else {
                        System.out.println("Debes iniciar sesión para extraer dinero");
                    }
                    break;
                case 7:
                    if (clienteActual != null) {
                        service.consultarSaldo(clienteActual);
                    } else {
                        System.out.println("Debes iniciar sesión para ver tu saldo");
                    }
                    break;
                case 8:
                    if (clienteActual != null) {
                        service.transferir(clienteActual, clientes);
                    } else {
                        System.out.println("Debes iniciar sesión para ver tu saldo");
                    }
                    break;
                case 9:
                    if (clienteActual != null) {
                        service.getHistorial(clienteActual);
                    } else {
                        System.out.println("Debes iniciar sesión para consultar el historial");
                    }
            }
        } while (opcion != 0);
    }
}
