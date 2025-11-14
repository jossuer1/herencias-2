import java.util.InputMismatchException; // sirve para cuando el usuario ingresa algo que no es del tipo que se solicita
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcion = 0;

        Cliente cliente = null;
        Empleado empleado = new Empleado("Mario", "9999999", "Quito", "099999999");

        do {
            System.out.println("\n--- MENU PRINCIPAL ---");
            System.out.println("1. Registrar Cliente");
            System.out.println("2. Ingresar como Cliente");
            System.out.println("3. Ingresar como Empleado");
            System.out.println("4. Salir");
            System.out.print("Seleccione: ");

            try {
                opcion = sc.nextInt();   // Aquí podría fallar si el usuario pone letras
                sc.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("ERROR: Debe ingresar un número.");
                sc.nextLine();
                continue;
            }

            switch (opcion) {

                case 1:
                    System.out.print("Nombre: ");
                    String n = sc.nextLine();

                    System.out.print("Cedula: ");
                    String c = sc.nextLine();

                    System.out.print("Direccion: ");
                    String d = sc.nextLine();

                    System.out.print("Telefono: ");
                    String t = sc.nextLine();

                    cliente = new Cliente(n, c, d, t);
                    System.out.println("Cliente registrado correctamente.");
                    break;

                case 2:
                    if (cliente == null) {
                        System.out.println("Primero registre un cliente.");
                    } else {
                        cliente.mostrarRol();
                        cliente.verResumenFinanciero();
                    }
                    break;

                case 3:
                    System.out.print("Usuario: ");
                    String u = sc.nextLine();

                    System.out.print("Clave: ");
                    String p = sc.nextLine();

                    if (empleado.autenticarEmpleado(u, p)) {
                        empleado.mostrarRol();
                        empleado.atenderCliente();
                    } else {
                        System.out.println("Credenciales incorrectas.");
                    }
                    break;

                case 4:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción no válida. Intente otra vez.");
            }

        } while (opcion != 4);

        sc.close();
    }
}
