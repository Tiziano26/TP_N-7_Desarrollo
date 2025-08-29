import java.util.Scanner;

public class AppEstudiantes {

	public static void main(String[] args) {
		 ControladorEstudiante controlador = new ControladorEstudiante();
	        VistaAgregarEstudiante vistaAgregar = new VistaAgregarEstudiante(controlador);
	        VistaListaEstudiantes vistaLista = new VistaListaEstudiantes(controlador);
	        VistaBuscarEstudiante vistaBuscar = new VistaBuscarEstudiante(controlador);

	        Scanner sc = new Scanner(System.in);
	        int opcion;
	        do {
	            System.out.println("\n=== GESTIÓN DE ESTUDIANTES ===");
	            System.out.println("1. Agregar estudiante");
	            System.out.println("2. Ver lista de estudiantes");
	            System.out.println("3. Buscar estudiante");
	            System.out.println("4. Eliminar estudiante");
	            System.out.println("0. Salir");
	            System.out.print("Opción: ");
	            opcion = sc.nextInt();
	            sc.nextLine(); // limpiar buffer

	            switch (opcion) {
	                case 1 -> vistaAgregar.mostrarFormulario();
	                case 2 -> vistaLista.mostrarLista();
	                case 3 -> vistaBuscar.mostrarBusqueda();
	                case 4 -> {
	                    System.out.print("Ingrese el nombre del estudiante a eliminar: ");
	                    String nombre = sc.nextLine();
	                    if (controlador.eliminarEstudiante(nombre))
	                        System.out.println("✅ Estudiante eliminado.");
	                    else
	                        System.out.println("⚠️ No se encontró el estudiante.");
	                }
	                case 0 -> System.out.println("👋 Saliendo...");
	                default -> System.out.println("❌ Opción inválida.");
	            }
	        } while (opcion != 0);
	    }
	}
