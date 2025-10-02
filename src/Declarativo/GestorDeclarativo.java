package Declarativo;

import java.util.*;

public class GestorDeclarativo {

    private List<String> tareas;
    private Scanner scanner;
    private Map<String, Runnable> operaciones;

    public GestorDeclarativo() {
        this.tareas = new ArrayList<>();
        this.scanner = new Scanner(System.in);

        this.operaciones = new LinkedHashMap<>();
        operaciones.put("1", this::operacionAgregar);
        operaciones.put("2", this::operacionListar);
        operaciones.put("3", this::operacionEliminar);
    }

    private void operacionAgregar() {
        System.out.print("\nDescripcion de la tarea: ");

        Optional.ofNullable(scanner.nextLine())
                .filter(t -> !t.trim().isEmpty())
                .ifPresentOrElse(
                        tarea -> {
                            tareas.add(tarea);
                            System.out.println("Tarea agregada");
                        },
                        () -> System.out.println("La tarea no puede estar vacia")
                );
    }

    private void operacionListar() {
        System.out.println("\nLISTA DE TAREAS:");

        Optional.of(tareas)
                .filter(lista -> !lista.isEmpty())
                .ifPresentOrElse(
                        lista -> lista.stream()
                                .map(t -> String.format("%d. %s",
                                        lista.indexOf(t) + 1, t))
                                .forEach(System.out::println),
                        () -> System.out.println("No hay tareas registradas")
                );

        Optional.of(tareas)
                .filter(lista -> !lista.isEmpty())
                .ifPresent(lista ->
                        System.out.println("\nTotal: " + lista.size() + " tarea(s)")
                );
    }

    private void operacionEliminar() {
        operacionListar();

        if (tareas.isEmpty()) return;

        System.out.print("\nNumero de tarea a eliminar: ");
        int numero = scanner.nextInt() - 1;
        scanner.nextLine();

        Optional.of(numero)
                .filter(idx -> idx >= 0 && idx < tareas.size())
                .ifPresentOrElse(
                        idx -> {
                            String eliminada = tareas.remove((int) idx);
                            System.out.println("Tarea eliminada: \"" + eliminada + "\"");
                        },
                        () -> System.out.println("Numero de tarea invalido")
                );
    }

    private void mostrarMenu() {
        System.out.println("\nMENU");
        System.out.println("1. Agregar tarea");
        System.out.println("2. Listar tareas");
        System.out.println("3. Eliminar tarea");
        System.out.println("4. Salir");
        System.out.print("Opcion: ");
    }

    private void ejecutarOperacion(String opcion) {
        Optional.ofNullable(operaciones.get(opcion))
                .ifPresentOrElse(
                        Runnable::run,
                        () -> {
                            if (!opcion.equals("4")) {
                                System.out.println("Opcion invalida");
                            }
                        }
                );
    }

    public void ejecutar() {
        System.out.println("GESTOR DE TAREAS - DECLARATIVO");

        String opcion;
        do {
            mostrarMenu();
            opcion = scanner.nextLine();
            ejecutarOperacion(opcion);
        } while (!opcion.equals("4"));

        System.out.println("\nHasta pronto!");
    }

    public static void main(String[] args) {
        GestorDeclarativo gestor = new GestorDeclarativo();
        gestor.ejecutar();
    }
}
