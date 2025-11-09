import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Vehiculo cocheA = null;
        Vehiculo cocheB = null;
        Vehiculo motoA  = null;

        try {
            cocheA = new Coche("LBC-456", "Honda", "City", 32.5, 4);
            cocheB = new Coche("PTX-909", "Ford", "Mustang", 75.0, 2);
            motoA  = new Motocicleta("MCY-777", "Kawasaki", "Ninja 300", 20.0, 300);
        } catch (DatosInvalidosException e) {
            System.err.println("Error al crear los vehículos: " + e.getMessage());
            return;
        }

        System.out.println("=== VEHÍCULOS DISPONIBLES ===");
        System.out.println(cocheA);
        System.out.println(cocheB);
        System.out.println(motoA);
        System.out.println("=============================");
        System.out.println("Vehículos creados: " + Vehiculo.getContadorVehiculos() + "\n");

        Scanner sc = new Scanner(System.in);

        try {
            
            // Bucle para placa válida
            Vehiculo seleccionado = null;
            while (seleccionado == null) {
                System.out.print("Ingrese la placa del vehículo a alquilar: ");
                String placaBuscada = sc.nextLine().trim();

                if (cocheA.getPlaca().equalsIgnoreCase(placaBuscada)) {
                    seleccionado = cocheA;
                } else if (cocheB.getPlaca().equalsIgnoreCase(placaBuscada)) {
                    seleccionado = cocheB;
                } else if (motoA.getPlaca().equalsIgnoreCase(placaBuscada)) {
                    seleccionado = motoA;
                } else {
                    System.out.println("No existe un vehículo con esa placa. Intente nuevamente.\n");
                }
            }

            // Bucle para días válidos
            int dias = 0;
            boolean valido = false;
            while (!valido) {
                System.out.print("Ingrese número de días de alquiler: ");
                try {
                    dias = sc.nextInt();
                    sc.nextLine(); // limpiar buffer

                    if (dias <= 0) {
                        throw new IllegalArgumentException("El número de días debe ser mayor que 0.");
                    }

                    valido = true;

                } catch (InputMismatchException ime) {
                    System.err.println("Error: Debe ingresar un número entero.");
                    sc.nextLine(); // limpiar entrada inválida
                } catch (IllegalArgumentException iae) {
                    System.err.println(iae.getMessage());
                }
            }

            // Cálculo y salida
            double total = seleccionado.getPrecioDia() * dias;

            System.out.println("\n--- RESUMEN DE ALQUILER ---");
            System.out.println("Vehículo: " + seleccionado);
            System.out.println("Días: " + dias);
            System.out.printf("Total a pagar: %.2f\n", total);

        } finally {
            sc.close();
            System.out.println("\nPrograma finalizado.");
        }
    }
}
