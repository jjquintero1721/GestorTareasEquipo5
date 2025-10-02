package OOP;
import java.util.*;

class Tarea {
    private int id;
    private String descripcion;

    public Tarea(int id, String descripcion) {
        this.id = id;
        this.descripcion = descripcion;
    }

    public int getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    @Override
    public String toString() {
        return String.format("ID:%d - %s", id, descripcion);
    }
}

class GestorTareas {
    private List<Tarea> tareas;
    private int contadorId;

    public GestorTareas() {
        this.tareas = new ArrayList<>();
        this.contadorId = 1;
    }

    public void agregarTarea(String descripcion) {
        Tarea nuevaTarea = new Tarea(contadorId++, descripcion);
        tareas.add(nuevaTarea);
        System.out.println("Tarea agregada: " + nuevaTarea);
    }

    public void listarTareas() {
        if (tareas.isEmpty()) {
            System.out.println("No hay tareas registradas");
            return;
        }

        System.out.println("\nLISTA DE TAREAS:");
        for (Tarea tarea : tareas) {
            System.out.println(tarea);
        }
        System.out.println("\nTotal: " + tareas.size() + " tarea(s)");
    }

    public boolean eliminarTarea(int id) {
        for (int i = 0; i < tareas.size(); i++) {
            if (tareas.get(i).getId() == id) {
                Tarea tareaEliminada = tareas.remove(i);
                System.out.println("Tarea eliminada: " + tareaEliminada.getDescripcion());
                return true;
            }
        }
        return false;
    }

    public int cantidadTareas() {
        return tareas.size();
    }
}

public class GestorOOP {
    private GestorTareas gestor;
    private Scanner scanner;

    public GestorOOP() {
        this.gestor = new GestorTareas();
        this.scanner = new Scanner(System.in);
    }

    public void ejecutar() {
        System.out.println("GESTOR DE TAREAS - OOP");

        boolean continuar = true;

        while (continuar) {
            mostrarMenu();
            int opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    agregarTarea();
                    break;
                case 2:
                    gestor.listarTareas();
                    break;
                case 3:
                    eliminarTarea();
                    break;
                case 4:
                    continuar = false;
                    System.out.println("\nHasta pronto!");
                    break;
                default:
                    System.out.println("Opcion invalida");
            }
        }
    }

    private void mostrarMenu() {
        System.out.println("\nMENU");
        System.out.println("1. Agregar tarea");
        System.out.println("2. Listar tareas");
        System.out.println("3. Eliminar tarea");
        System.out.println("4. Salir");
        System.out.print("Opcion: ");
    }

    private void agregarTarea() {
        System.out.print("\nDescripcion de la tarea: ");
        String descripcion = scanner.nextLine();
        gestor.agregarTarea(descripcion);
    }

    private void eliminarTarea() {
        gestor.listarTareas();
        if (gestor.cantidadTareas() == 0) return;

        System.out.print("\nID de la tarea a eliminar: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        if (!gestor.eliminarTarea(id)) {
            System.out.println("Tarea no encontrada");
        }
    }

    public static void main(String[] args) {
        GestorOOP app = new GestorOOP();
        app.ejecutar();
    }
}
