import java.util.ArrayList;
import java.util.Scanner;

public class PrincipalCuenta {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Cuenta> listaCuentas = new ArrayList<>();
        Cuenta cuentaActual = null;

        int opcion;

        do {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Crear cuenta");
            System.out.println("2. Cantidad de cuentas creadas");
            System.out.println("3. Listar cuentas");
            System.out.println("4. Seleccionar cuenta actual");
            System.out.println("5. Asignar nombre cuenta habiente");
            System.out.println("6. Depositar");
            System.out.println("7. Retirar");
            System.out.println("8. Consultar saldo");
            System.out.println("9. Consultar estado de la cuenta");
            System.out.println("10. Salir");
            System.out.print("Seleccione opción: ");

            opcion = sc.nextInt();

            switch(opcion) {

            case 1:
                System.out.println("1. Crear cuenta con nombre");
                System.out.println("2. Crear cuenta sin nombre");
                int tipo = sc.nextInt();
            
                System.out.print("Saldo inicial: ");
                double saldo = sc.nextDouble();
            
                Cuenta nueva;
            
                if (tipo == 1) {
                    sc.nextLine();
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    nueva = new Cuenta(nombre, saldo);
                } else {
                    nueva = new Cuenta(saldo);
                }
            
                listaCuentas.add(nueva);
                System.out.println("Cuenta creada: " + nueva.getCodCuenta());
                break;

                case 2:
                    System.out.println("Total cuentas: " + Cuenta.getCantCuentasCreadas());
                    break;

                case 3:
                    if (listaCuentas.isEmpty()) {
                        System.out.println("No hay cuentas creadas.");
                    } else {
                        for (int i = 0; i < listaCuentas.size(); i++) {
                            System.out.println(i + ". " + listaCuentas.get(i).toString());
                        }
                    }
                    break;

                case 4:
                    if (listaCuentas.isEmpty()) {
                        System.out.println("No hay cuentas para seleccionar.");
                    } else {
                        System.out.print("Ingrese índice de la cuenta: ");
                        int index = sc.nextInt();

                        if (index >= 0 && index < listaCuentas.size()) {
                            cuentaActual = listaCuentas.get(index);
                            System.out.println("Cuenta seleccionada: " + cuentaActual.getCodCuenta());
                        } else {
                            System.out.println("Índice inválido.");
                        }
                    }
                    break;

                case 5:
                    if (cuentaActual != null) {
                        sc.nextLine();
                        System.out.print("Ingrese nombre: ");
                        String nombre = sc.nextLine();
                        cuentaActual.setNombreCuentaHabiente(nombre);
                        System.out.println("Nombre asignado.");
                    } else {
                        System.out.println("Debe seleccionar una cuenta primero.");
                    }
                    break;

                case 6:
                    if (cuentaActual != null) {
                        System.out.print("Monto a depositar: ");
                        double monto = sc.nextDouble();
                        cuentaActual.depositar(monto);
                        System.out.println("Depósito realizado.");
                    } else {
                        System.out.println("Seleccione una cuenta primero.");
                    }
                    break;

                case 7:
                    if (cuentaActual != null) {
                        System.out.print("Monto a retirar: ");
                        double monto = sc.nextDouble();
                        cuentaActual.retirar(monto);
                        System.out.println("Operación realizada.");
                    } else {
                        System.out.println("Seleccione una cuenta primero.");
                    }
                    break;

                case 8:
                    if (cuentaActual != null) {
                        System.out.println("Saldo actual: " + cuentaActual.getSaldo());
                    } else {
                        System.out.println("Seleccione una cuenta primero.");
                    }
                    break;

                case 9:
                    if (cuentaActual != null) {
                        System.out.println(cuentaActual.toString());
                    } else {
                        System.out.println("Seleccione una cuenta primero.");
                    }
                    break;

                case 10:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while(opcion != 10);

        sc.close();
    }
}