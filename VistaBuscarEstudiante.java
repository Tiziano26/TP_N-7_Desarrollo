import java.util.Scanner;

public class VistaBuscarEstudiante {
	private ControladorEstudiante controlador;

    public VistaBuscarEstudiante(ControladorEstudiante controlador) {
        this.controlador = controlador;
    }

    public void mostrarBusqueda() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese nombre o apellido a buscar: ");
        String nombre = sc.nextLine();
        ModeloEstudiante encontrado = controlador.buscarEstudiante(nombre);

        if (encontrado != null) {
            System.out.println("✅ Estudiante encontrado: " + encontrado);
        } else {
            System.out.println("⚠️ No se encontró ningún estudiante con ese nombre/apellido.");
        }
    }
}