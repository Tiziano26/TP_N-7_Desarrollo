import java.util.List;

public class VistaListaEstudiantes {
	private ControladorEstudiante controlador;

    public VistaListaEstudiantes(ControladorEstudiante controlador) {
        this.controlador = controlador;
    }

    public void mostrarLista() {
        List<ModeloEstudiante> lista = controlador.listarEstudiantes();
        System.out.println("\n📋 Lista de Estudiantes:");
        for (ModeloEstudiante est : lista) {
            System.out.println(est);
        }
    }
}