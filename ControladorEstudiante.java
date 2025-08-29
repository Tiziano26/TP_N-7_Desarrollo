import java.util.List;

public class ControladorEstudiante {
	private RepositorioEstudiante repositorio = new RepositorioEstudiante();

    public void agregarEstudiante(String nombre, String apellido, String fechaNacimiento, String curso) {
        ModeloEstudiante est = new ModeloEstudiante(nombre, apellido, fechaNacimiento, curso);
        repositorio.agregar(est);
    }

    public List<ModeloEstudiante> listarEstudiantes() {
        return repositorio.listar();
    }

    public ModeloEstudiante buscarEstudiante(String nombre) {
        return repositorio.buscar(nombre);
    }

    public boolean eliminarEstudiante(String nombre) {
        return repositorio.eliminar(nombre);
    }
}

