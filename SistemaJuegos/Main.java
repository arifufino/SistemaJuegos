package Tareas.SistemaJuegos;

// Archivo: Main.java
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static ArrayList<Juegos> juegos = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Nota: Para probar el sistema, usa la opción 1 del menú para registrar al menos 5 juegos
        // (por ejemplo, 3 MarioBros y 2 CarreraVehiculos) y luego las opciones 2, 3 o 4 para consultarlos.

        // Menú principal
        mostrarMenu();
    }

    private static void mostrarMenu() {
        int opcion;
        do {
            System.out.println("\n=== Menú de Gestión de Juegos ===");
            System.out.println("1. Registrar nuevo juego");
            System.out.println("2. Consultar todos los juegos");
            System.out.println("3. Buscar juegos por nombre");
            System.out.println("4. Filtrar por tipo de juego");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = 0;
            boolean validoOpcion = false;
            while (!validoOpcion) {
                try {
                    opcion = Integer.parseInt(scanner.nextLine().trim());
                    if (opcion < 1 || opcion > 5) {
                        System.out.print("Opción inválida. Intente de nuevo: ");
                    } else {
                        validoOpcion = true;
                    }
                } catch (NumberFormatException e) {
                    System.out.print("Entrada inválida. Ingrese un número entero: ");
                }
            }

            switch (opcion) {
                case 1:
                    registrarJuego();
                    break;
                case 2:
                    listarJuegos();
                    break;
                case 3:
                    buscarPorNombre();
                    break;
                case 4:
                    filtrarPorTipo();
                    break;
                case 5:
                    System.out.println("¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 5);
        scanner.close();
    }

    private static void registrarJuego() {
        System.out.println("\n--- Registro de Juego ---");
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine().trim();
        if (nombre.isEmpty()) {
            System.out.println("El nombre no puede estar vacío. Registro cancelado.");
            return;
        }

        System.out.print("Desarrollador: ");
        String desarrollador = scanner.nextLine().trim();
        if (desarrollador.isEmpty()) {
            System.out.println("El desarrollador no puede estar vacío. Registro cancelado.");
            return;
        }

        System.out.print("Año de lanzamiento: ");
        int año = 0;
        boolean validoAño = false;
        while (!validoAño) {
            try {
                año = Integer.parseInt(scanner.nextLine().trim());
                if (año <= 0) {
                    System.out.print("El año de lanzamiento debe ser un número positivo. Intente de nuevo: ");
                } else {
                    validoAño = true;
                }
            } catch (NumberFormatException e) {
                System.out.print("Entrada inválida. Ingrese un número entero positivo: ");
            }
        }
        if (año <= 0) {
            System.out.println("El año de lanzamiento debe ser un número positivo. Registro cancelado.");
            return;
        }

        System.out.println("Tipo de juego:");
        System.out.println("1. Mario Bros");
        System.out.println("2. Carrera de Vehículos");
        System.out.print("Seleccione (1 o 2): ");
        int tipo = 0;
        boolean validoTipo = false;
        while (!validoTipo) {
            try {
                tipo = Integer.parseInt(scanner.nextLine().trim());
                if (tipo < 1 || tipo > 2) {
                    System.out.print("Tipo de juego inválido. Intente de nuevo: ");
                } else {
                    validoTipo = true;
                }
            } catch (NumberFormatException e) {
                System.out.print("Entrada inválida. Ingrese un número entero: ");
            }
        }
        if (tipo != 1 && tipo != 2) {
            System.out.println("Tipo de juego inválido. Registro cancelado.");
            return;
        }

        Juegos juego = null;
        if (tipo == 1) {
            System.out.print("Número de niveles: ");
            int niveles = 0;
            boolean validoNiveles = false;
            while (!validoNiveles) {
                try {
                    niveles = Integer.parseInt(scanner.nextLine().trim());
                    if (niveles <= 0) {
                        System.out.print("El número de niveles debe ser un número positivo. Intente de nuevo: ");
                    } else {
                        validoNiveles = true;
                    }
                } catch (NumberFormatException e) {
                    System.out.print("Entrada inválida. Ingrese un número entero positivo: ");
                }
            }
            if (niveles <= 0) {
                System.out.println("El número de niveles debe ser un número positivo. Registro cancelado.");
                return;
            }
            juego = new MarioBros(nombre, desarrollador, año, niveles);
        } else if (tipo == 2) {
            System.out.print("Número máximo de jugadores: ");
            int jugadores = 0;
            boolean validoJugadores = false;
            while (!validoJugadores) {
                try {
                    jugadores = Integer.parseInt(scanner.nextLine().trim());
                    if (jugadores <= 0) {
                        System.out.print("El número máximo de jugadores debe ser un número positivo. Intente de nuevo: ");
                    } else {
                        validoJugadores = true;
                    }
                } catch (NumberFormatException e) {
                    System.out.print("Entrada inválida. Ingrese un número entero positivo: ");
                }
            }
            if (jugadores <= 0) {
                System.out.println("El número máximo de jugadores debe ser un número positivo. Registro cancelado.");
                return;
            }
            juego = new CarreraVehiculos(nombre, desarrollador, año, jugadores);
        }

        if (juego != null) {
            juegos.add(juego);
            System.out.println("Juego registrado exitosamente.");
        }
    }

    private static void listarJuegos() {
        if (juegos.isEmpty()) {
            System.out.println("No hay juegos registrados.");
            return;
        }

        System.out.println("\n--- Lista de Todos los Juegos ---");
        // Polimorfismo: llamar al método abstracto en cada objeto
        for (Juegos juego : juegos) {
            juego.mostrarDetalles();
        }
        System.out.println("Total de juegos: " + juegos.size());
    }

    private static void buscarPorNombre() {
        if (juegos.isEmpty()) {
            System.out.println("No hay juegos registrados.");
            return;
        }

        System.out.print("\nIngrese el nombre a buscar (parcial o completo): ");
        String nombreBuscar = scanner.nextLine().trim().toLowerCase();

        if (nombreBuscar.isEmpty()) {
            System.out.println("El nombre de búsqueda no puede estar vacío.");
            return;
        }

        System.out.println("\n--- Resultados de Búsqueda por Nombre ---");
        boolean encontrado = false;
        // Polimorfismo: llamar al método abstracto en objetos coincidentes
        for (Juegos juego : juegos) {
            if (juego.getNombre().toLowerCase().contains(nombreBuscar)) {
                juego.mostrarDetalles();
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontraron juegos con ese nombre.");
        }
    }

    private static void filtrarPorTipo() {
        if (juegos.isEmpty()) {
            System.out.println("No hay juegos registrados.");
            return;
        }

        System.out.println("\nTipo de juego para filtrar:");
        System.out.println("1. Mario Bros");
        System.out.println("2. Carrera de Vehículos");
        System.out.print("Seleccione (1 o 2): ");
        int tipo = 0;
        boolean validoTipo = false;
        while (!validoTipo) {
            try {
                tipo = Integer.parseInt(scanner.nextLine().trim());
                if (tipo < 1 || tipo > 2) {
                    System.out.print("Tipo inválido. Intente de nuevo: ");
                } else {
                    validoTipo = true;
                }
            } catch (NumberFormatException e) {
                System.out.print("Entrada inválida. Ingrese un número entero: ");
            }
        }

        String tipoFiltro = (tipo == 1) ? "MarioBros" : (tipo == 2) ? "CarreraVehiculos" : null;
        if (tipoFiltro == null) {
            System.out.println("Tipo inválido.");
            return;
        }

        System.out.println("\n--- Juegos Filtrados por Tipo (" + tipoFiltro + ") ---");
        boolean encontrado = false;
        // Polimorfismo: llamar al método abstracto en objetos filtrados
        for (Juegos juego : juegos) {
            if (juego.getTipo().equals(tipoFiltro)) {
                juego.mostrarDetalles();
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No hay juegos de este tipo.");
        }
    }
}