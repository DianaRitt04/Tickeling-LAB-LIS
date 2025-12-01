import java.util.InputMismatchException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        SistemaTicketing sistema = new SistemaTicketing();
        Scanner scanner = new Scanner(System.in);
        
        // --- Datos de prueba ---
        Usuario u1 = new Usuario("U101", "Juan Pérez", "Estudiante");
        Usuario u2 = new Usuario("U102", "Ana García", "Personal");
        Equipo e1 = new Equipo("PC-05");
        Equipo e2 = new Equipo("PC-12");

        // Pre-carga de datos para facilitar las pruebas
        sistema.registrarIncidencia(u1, e1, "El ratón no responde.", TipoFalla.HARDWARE); // INC-0001 (ABIERTA)
        sistema.registrarIncidencia(u2, e2, "No puedo iniciar sesión, error de software.", TipoFalla.SOFTWARE); // INC-0002 (ABIERTA)

        int opcion = 0;
        
        do {
            System.out.println("\n===============================================");
            System.out.println("  SISTEMA DE TICKETING LAB-LIS (POO)");
            System.out.println("===============================================");
            System.out.println("1. Registrar Nueva Incidencia (Usuario)");
            System.out.println("2. Ver Incidencias Abiertas / Pendientes");
            System.out.println("3. Asignar Técnico y Prioridad (Administrador)");
            System.out.println("4. Cambiar Estado de Incidencia (Técnico)");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            
            try {
                opcion = scanner.nextInt();
                scanner.nextLine(); // Consumir el salto de línea
            } catch (InputMismatchException e) {
                System.out.println("Entrada no válida. Por favor, ingrese un número.");
                scanner.nextLine();
                opcion = 0;
                continue;
            }

            switch (opcion) {
                case 1:
                    registrarNuevaIncidencia(sistema, scanner, u1, e1);
                    break;
                case 2:
                    mostrarIncidenciasAbiertas(sistema);
                    break;
                case 3:
                    asignarTecnicoIncidencia(sistema, scanner);
                    break;
                case 4:
                    cambiarEstadoIncidencia(sistema, scanner);
                    break;
                case 5:
                    System.out.println("Saliendo del sistema. ¡Adiós!");
                    break;
                default:
                    System.out.println("Opción no reconocida. Intente de nuevo.");
            }
        } while (opcion != 5);
        
        scanner.close();
    }

    // --- Métodos Auxiliares para Interacción del Menú ---

    private static void registrarNuevaIncidencia(SistemaTicketing sistema, Scanner scanner, Usuario uDefault, Equipo eDefault) {
        System.out.println("\n--- REGISTRO DE INCIDENCIA ---");
        System.out.print("Descripción de la falla: ");
        String descripcion = scanner.nextLine();
        
        // Simulación: Asumimos que el usuario y equipo son pre-cargados o seleccionados
        
        System.out.print("Tipo de Falla (HARDWARE, SOFTWARE, RED): ");
        String tipoStr = scanner.nextLine().toUpperCase();
        
        try {
            TipoFalla tipo = TipoFalla.valueOf(tipoStr);
            Incidencia nueva = sistema.registrarIncidencia(uDefault, eDefault, descripcion, tipo);
            System.out.println("Incidencia registrada con éxito. ID: " + nueva.getIdIncidencia());
        } catch (IllegalArgumentException e) {
            System.out.println(" Error: Tipo de Falla no válido.");
        }
    }

    private static void mostrarIncidenciasAbiertas(SistemaTicketing sistema) {
        System.out.println("\n--- INCIDENCIAS ABIERTAS (Esperando asignación) ---");
        sistema.filtrarPorEstado(Estado.ABIERTA).forEach(System.out::println);
        
        System.out.println("\n--- INCIDENCIAS PENDIENTES (Priorizadas, esperando técnico) ---");
        sistema.filtrarPorEstado(Estado.PENDIENTE).forEach(System.out::println);
    }
    
    private static void asignarTecnicoIncidencia(SistemaTicketing sistema, Scanner scanner) {
        System.out.println("\n--- ASIGNACIÓN DE TÉCNICO ---");
        
        // Muestra técnicos disponibles (Importante para la nueva lógica)
        System.out.println("--- Técnicos Disponibles: ---");
        sistema.getTecnicos().forEach(t -> System.out.println(t.toString()));
        System.out.println("-----------------------------");

        System.out.print("Ingrese ID de Incidencia a asignar (Ej: INC-0001): ");
        String idIncidencia = scanner.nextLine();
        
        System.out.print("Ingrese ID de Técnico a asignar (Ej: T001): ");
        String idTecnico = scanner.nextLine();

        System.out.print("Ingrese Prioridad (ALTA, MEDIA, BAJA): ");
        String prioridadStr = scanner.nextLine().toUpperCase();
        
        try {
            Prioridad prioridad = Prioridad.valueOf(prioridadStr);
            // Primero, aseguramos que la incidencia esté en PENDIENTE para ser asignada
            sistema.cambiarEstado(idIncidencia, Estado.PENDIENTE); 
            
            // Luego, intentamos la asignación, que verifica disponibilidad
            sistema.asignarTecnico(idIncidencia, idTecnico, prioridad);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: Prioridad no válida. Use ALTA, MEDIA o BAJA.");
        }
    }

    private static void cambiarEstadoIncidencia(SistemaTicketing sistema, Scanner scanner) {
        System.out.println("\n--- CAMBIO DE ESTADO (TÉCNICO) ---");
        System.out.print("Ingrese ID de Incidencia a actualizar (Ej: INC-0001): ");
        String idIncidencia = scanner.nextLine();
        
        System.out.print("Nuevo Estado (EN_PROCESO, FINALIZADA, CERRADA): ");
        String nuevoEstadoStr = scanner.nextLine().toUpperCase();
        
        try {
            Estado nuevoEstado = Estado.valueOf(nuevoEstadoStr);

            sistema.cambiarEstado(idIncidencia, nuevoEstado);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: Estado no válido.");
        }
    }
}
