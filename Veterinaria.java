
import java.util.ArrayList;
import java.util.Scanner;

public class Veterinaria {

    private ArrayList<Mascota> mascotas = new ArrayList<>();
    private ArrayList<Cita> citas = new ArrayList<>();
    private Scanner scan = new Scanner(System.in);

    public void registrarMascotas() {
        System.out.print("Número de mascotas a registrar: ");
        Integer numeroMascotas = scan.nextInt();
        scan.nextLine();

        for (Integer i = 0; i < numeroMascotas; i++) {
            System.out.println("\n--- Mascota " + (i + 1) + " ---");
            System.out.print("Nombre: ");
            String nombre = scan.nextLine();
            System.out.print("Tipo de animal: ");
            String tipo = scan.nextLine();
            System.out.print("Edad: ");
            Integer edad = scan.nextInt();
            scan.nextLine();

            mascotas.add(new Mascota(nombre, tipo, edad));
        }
    }

    public void agendarCitas() {
        if (mascotas.isEmpty()) {
            System.out.println("No hay mascotas registradas, primero agrega una.");
            return;
        }

        System.out.print("¿Cuántas citas deseas agendar?: ");
        Integer cantidadCitas = scan.nextInt();
        scan.nextLine();

        System.out.print("Selecciona la mascota: ");
        for (Integer i = 0; i < cantidadCitas; i++) {
            System.out.println("\n--- Cita " + (i + 1) + " ---");

            for (int j = 0; j < mascotas.size(); j++) {
                System.out.println((j + 1) + ". " + mascotas.get(j).nombre + " (" + mascotas.get(j).tipoAnimal + ")");
            }

            Integer opcionMascota = scan.nextInt();
            scan.nextLine();
            do {

                if (opcionMascota < 1 || opcionMascota > mascotas.size()) {
                    System.out.println("Opción inválida, intenta de nuevo.");
                }
            } while (opcionMascota < 1 || opcionMascota > mascotas.size());

            Mascota mascotaSeleccionada = mascotas.get(opcionMascota - 1);

            System.out.print("Fecha (dd-mm-aaaa): ");
            String fecha = scan.nextLine();
            System.out.print("Hora (ej: 10:00 AM): ");
            String hora = scan.nextLine();
            System.out.print("Motivo: ");
            String motivo = scan.nextLine();

            citas.add(new Cita(fecha, hora, motivo, mascotaSeleccionada));
        }
    }

    public void mostrarCitas() {
        System.out.println("\nListado de Citas:");
        if (citas.isEmpty()) {
            System.out.println("No hay citas registradas.");
        } else {
            for (Cita c : citas) {
                System.out.println("Cita para " + c.mascota.nombre + " (" + c.mascota.tipoAnimal + ") el " + c.fecha + " a las " + c.hora + " por " + c.motivo + ".");
            }
        }
    }

}
