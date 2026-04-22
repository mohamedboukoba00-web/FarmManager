import dao.AnimalDAO;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;
import modelo.Animal;

public class Main {
    private static AnimalDAO animalDAO;
    private static Scanner scanner;

    public static void main(String[] args) {
        animalDAO = new AnimalDAO();
        scanner = new Scanner(System.in);

        System.out.println("=== GESTIÓN DE ANIMALES - FARM MANAGER ===");
        boolean salir = false;

        while (!salir) {
            mostrarMenu();
            int opcion = leerOpcion();

            switch (opcion) {
                case 1:
                    agregarAnimal();
                    break;
                case 2:
                    eliminarAnimal();
                    break;
                case 3:
                    listarAnimales();
                    break;
                case 4:
                    buscarAnimal();
                    break;
                case 5:
                    salir = true;
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
            }
        }

        animalDAO.cerrarConexion();
        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n=== MENÚ PRINCIPAL ===");
        System.out.println("1. Agregar animal");
        System.out.println("2. Eliminar animal");
        System.out.println("3. Listar todos los animales");
        System.out.println("4. Buscar animal por crotal");
        System.out.println("5. Salir");
        System.out.print("Elige una opción: ");
    }

    private static int leerOpcion() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void agregarAnimal() {
        try {
            System.out.println("\n=== AGREGAR NUEVO ANIMAL ===");

            System.out.print("Número de crotal: ");
            String crotal = scanner.nextLine();

            System.out.print("Especie: ");
            String especie = scanner.nextLine();

            System.out.print("Raza: ");
            String raza = scanner.nextLine();

            System.out.print("Fecha de nacimiento (YYYY-MM-DD): ");
            LocalDate fechaNacimiento = LocalDate.parse(scanner.nextLine());

            System.out.print("Peso (kg): ");
            double peso = Double.parseDouble(scanner.nextLine());

            System.out.print("Estado de salud (Sano/Enfermo): ");
            String estadoSalud = scanner.nextLine();

            System.out.print("Propósito (Leche/Carne/Reproducción): ");
            String proposito = scanner.nextLine();

            System.out.print("ID del corral (opcional, presiona Enter para omitir): ");
            String corralInput = scanner.nextLine();
            Integer corralId = corralInput.isEmpty() ? null : Integer.parseInt(corralInput);

            Animal animal = new Animal(crotal, especie, raza, fechaNacimiento, peso, estadoSalud, proposito, corralId);

            if (animalDAO.insertar(animal)) {
                System.out.println("Animal agregado exitosamente");
            } else {
                System.out.println("Error al agregar el animal");
            }
        } catch (Exception e) {
            System.err.println("Error al agregar animal: " + e.getMessage());
        }
    }

    private static void eliminarAnimal() {
        try {
            System.out.println("\n=== ELIMINAR ANIMAL ===");
            System.out.println("1. Eliminar por ID");
            System.out.println("2. Eliminar por número de crotal");
            System.out.print("Elige el método de eliminación: ");
            int metodo = Integer.parseInt(scanner.nextLine());

            boolean eliminado = false;

            if (metodo == 1) {
                System.out.print("ID del animal a eliminar: ");
                int id = Integer.parseInt(scanner.nextLine());
                eliminado = animalDAO.eliminarPorId(id);
            } else if (metodo == 2) {
                System.out.print("Número de crotal a eliminar: ");
                String crotal = scanner.nextLine();
                eliminado = animalDAO.eliminarPorCrotal(crotal);
            } else {
                System.out.println("Método no válido");
                return;
            }

            if (eliminado) {
                System.out.println("Animal eliminado exitosamente");
            } else {
                System.out.println("Error al eliminar el animal o no encontrado");
            }
        } catch (Exception e) {
            System.err.println("Error al eliminar animal: " + e.getMessage());
        }
    }

    private static void listarAnimales() {
        System.out.println("\n=== LISTADO DE ANIMALES ===");
        List<Animal> animales = animalDAO.listarTodos();

        if (animales.isEmpty()) {
            System.out.println("No hay animales registrados");
        } else {
            for (Animal animal : animales) {
                System.out.println(animal);
            }
        }
    }

    private static void buscarAnimal() {
        try {
            System.out.println("\n=== BUSCAR ANIMAL POR CROtal ===");
            System.out.print("Número de crotal a buscar: ");
            String crotal = scanner.nextLine();

            Animal animal = animalDAO.buscarPorCrotal(crotal);

            if (animal != null) {
                System.out.println("Animal encontrado:");
                System.out.println(animal);
            } else {
                System.out.println("No se encontró ningún animal con ese número de crotal");
            }
        } catch (Exception e) {
            System.err.println("Error al buscar animal: " + e.getMessage());
        }
    }
}