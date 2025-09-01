
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Integer opcion;

        Veterinaria veterinaria = new Veterinaria();

        do {
            System.out.println("\n=== Veterinaria ===");
            System.out.println("1. Registrar Mascotas");
            System.out.println("2. Agendar Citas");
            System.out.println("3. Mostrar Citas");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            

            opcion = scan.nextInt();
            scan.nextLine();
            switch (opcion) {
                case 1 ->
                    veterinaria.registrarMascotas();
                case 2 ->
                    veterinaria.agendarCitas();
                case 3 ->
                    veterinaria.mostrarCitas();
                case 0 ->
                    System.out.println("Cerrando el sistema...");
                default ->
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }
}
