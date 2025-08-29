import java.util.Scanner;

public class VistaAgregarEstudiante {
	private ControladorEstudiante controlador;

    public VistaAgregarEstudiante(ControladorEstudiante controlador) {
        this.controlador = controlador;
    }

    public void mostrarFormulario() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Apellido: ");
        String apellido = sc.nextLine();
        System.out.print("Fecha de nacimiento: ");
        String fechaNacimiento = sc.nextLine();
        System.out.print("Curso: ");
        String curso = sc.nextLine();

        controlador.agregarEstudiante(nombre, apellido, fechaNacimiento, curso);
        System.out.println("✅ Estudiante agregado con éxito.");
    }
}

