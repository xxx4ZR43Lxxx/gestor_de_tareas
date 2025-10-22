import java.util.ArrayList;
import java.util.Scanner;

public class GestorTareas {


    public static void main(String[] args) {


        ArrayList<Tarea> listaDeTareas = new ArrayList<>();


        Scanner scanner = new Scanner(System.in);


        while (true) {
            System.out.println("\n--- Gestor de Tareas ---");
            System.out.println("1. Agregar nueva tarea");
            System.out.println("2. Ver todas las tareas");
            System.out.println("3. Marcar tarea como completada");
            System.out.println("4. Salir");
            System.out.print("Elige una opción: ");


            int opcion = -1;
            try {

                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {

                System.out.println("Error: Por favor, introduce un número válido.");
                continue;
            }


            switch (opcion) {
                case 1:
                    // --- AGREGAR TAREA ---
                    System.out.print("Escribe la descripción de la tarea: ");
                    String descripcion = scanner.nextLine();
                    listaDeTareas.add(new Tarea(descripcion));
                    System.out.println("¡Tarea agregada!");
                    break;
                case 2:
                    // --- VER TAREAS ---
                    System.out.println("\n--- Lista de Tareas ---");
                    if (listaDeTareas.isEmpty()) {
                        System.out.println("No hay tareas pendientes.");
                    } else {

                        for (int i = 0; i < listaDeTareas.size(); i++) {
                            System.out.println((i + 1) + ". " + listaDeTareas.get(i));
                        }
                    }
                    break;
                case 3:

                    System.out.print("Introduce el número de la tarea a completar: ");
                    try {

                        int indice = Integer.parseInt(scanner.nextLine()) - 1;


                        if (indice >= 0 && indice < listaDeTareas.size()) {
                            listaDeTareas.get(indice).marcarCompletada();
                            System.out.println("¡Tarea marcada como completada!");
                        } else {
                            System.out.println("Error: Número de tarea no válido.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Error: Introduce un número.");
                    }
                    break;
                case 4:
                    // --- SALIR ---
                    System.out.println("¡Adiós!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Opción no válida. Inténtalo de nuevo.");
            }
        }
    }
}