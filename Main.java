import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        GestorProyectos gestor = new GestorProyectos(10);
        int opcion;

        do {
            System.out.println("--- ACADEMIA DE TIID - GESTIÓN DE PROYECTOS ---");
            System.out.println("1. [Docente] Registrar nuevo proyecto");
            System.out.println("2. [Docente] Actualizar estado de proyecto (Terminar)");
            System.out.println("3. [Director] Generar reporte de proyectos activos");
            System.out.println("4. [General] Mostrar todos los proyectos");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            while (!sc.hasNextInt()) {
                System.out.print("Ingrese un número válido: ");
                sc.next();
            }
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println("\n--- REGISTRO DE PROYECTO (INICIO DE CUATRIMESTRE) ---");
                    System.out.print("Folio único: ");
                    String folio = sc.nextLine().trim();

                    if (gestor.existeFolio(folio)) {
                        System.out.println("El folio ingresado ya está registrado.\n");
                        break;
                    }

                    System.out.print("Título del proyecto: ");
                    String titulo = sc.nextLine().trim();

                    System.out.print("Fecha de inicio (DD/MM/AAAA): ");
                    String fechaInicio = sc.nextLine().trim();

                    System.out.print("Fecha estimada de término (DD/MM/AAAA): ");
                    String fechaTermino = sc.nextLine().trim();

                    Proyecto nuevo = new Proyecto(folio, titulo, fechaInicio, fechaTermino);
                    if (gestor.registrarProyecto(nuevo)) {
                        System.out.println("Proyecto registrado exitosamente con estado ACTIVO.\n");
                    }
                    break;

                case 2:
                    System.out.println("\n--- ACTUALIZAR ESTADO DE PROYECTO ---");
                    System.out.print("Ingrese el folio del proyecto: ");
                    String folioBuscar = sc.nextLine().trim();

                    System.out.print("Nuevo estado (activo / terminado): ");
                    String nuevoEstado = sc.nextLine().trim();

                    if (!nuevoEstado.equalsIgnoreCase("activo") && !nuevoEstado.equalsIgnoreCase("terminado")) {
                        System.out.println("Estado no válido. Use 'activo' o 'terminado'.\n");
                        break;
                    }

                    if (gestor.actualizarEstado(folioBuscar, nuevoEstado)) {
                        System.out.println("Estado actualizado correctamente a: " + nuevoEstado.toUpperCase() + "\n");
                    } else {
                        System.out.println("No se encontró ningún proyecto con el folio especificado.\n");
                    }
                    break;

                case 3:
                    gestor.generarReporteActivos();
                    break;

                case 4:
                    gestor.listarTodos();
                    break;

                case 5:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción inválida.\n");
            }
        } while (opcion != 5);

        sc.close();
    }
}