package Estructurado;
import java.util.*;

    public class GestorEstructurado {

        // Variables globales
        static ArrayList<String> tareas = new ArrayList<>();
        static Scanner scanner = new Scanner(System.in);

        public static void main(String[] args) {
            System.out.println("╔══════════════════════════════════════╗");
            System.out.println("║   GESTOR DE TAREAS - ESTRUCTURADO   ║");
            System.out.println("╚══════════════════════════════════════╝");

            boolean continuar = true;


            while (continuar) {
                mostrarMenu();
                int opcion = leerOpcion();


                if (opcion == 1) {
                    agregarTarea();
                } else if (opcion == 2) {
                    listarTareas();
                } else if (opcion == 3) {
                    eliminarTarea();
                } else if (opcion == 4) {
                    continuar = false;
                    System.out.println("\n¡Hasta pronto!");
                } else {
                    System.out.println("✗ Opción inválida");
                }
            }
        }


        static void mostrarMenu() {
            System.out.println("\n════════ MENÚ ════════");
            System.out.println("1. Agregar tarea");
            System.out.println("2. Listar tareas");
            System.out.println("3. Eliminar tarea");
            System.out.println("4. Salir");
            System.out.println("══════════════════════");
            System.out.print("Selecciona una opción: ");
        }


        static int leerOpcion() {
            int opcion = scanner.nextInt();
            scanner.nextLine();
            return opcion;
        }


        static void agregarTarea() {
            System.out.print("\n📝 Ingrese la descripción de la tarea: ");
            String tarea = scanner.nextLine();


            tareas.add(tarea);

            System.out.println("✓ Tarea agregada exitosamente");
            System.out.println("  Total de tareas: " + tareas.size());
        }


        static void listarTareas() {
            System.out.println("\n📋 LISTA DE TAREAS:");
            System.out.println("═══════════════════════════════════");


            if (tareas.isEmpty()) {
                System.out.println("  No hay tareas registradas");
            } else {
                // Recorrer con un bucle for tradicional
                for (int i = 0; i < tareas.size(); i++) {
                    System.out.println("  " + (i + 1) + ". " + tareas.get(i));
                }
                System.out.println("\n  Total: " + tareas.size() + " tarea(s)");
            }
        }


        static void eliminarTarea() {

            listarTareas();

            if (tareas.isEmpty()) {
                return;
            }

            System.out.print("\n🗑  Ingrese el número de tarea a eliminar: ");
            int numero = scanner.nextInt();
            scanner.nextLine();


            int indice = numero - 1;


            if (indice >= 0 && indice < tareas.size()) {
                String tareaEliminada = tareas.get(indice);
                tareas.remove(indice);
                System.out.println("✓ Tarea eliminada: \"" + tareaEliminada + "\"");
            } else {
                System.out.println("✗ Número de tarea inválido");
            }
        }
    }

