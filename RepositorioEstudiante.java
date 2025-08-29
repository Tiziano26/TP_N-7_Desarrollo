import java.util.ArrayList;
import java.util.List;

public class RepositorioEstudiante {
    private List<ModeloEstudiante> lista = new ArrayList<>();

    public void agregar(ModeloEstudiante est) {
        lista.add(est);
    }

    public List<ModeloEstudiante> listar() {
        return lista;
    }

    public ModeloEstudiante buscar(String nombre) {
        for (ModeloEstudiante est : lista) {
            if (est.getNombre().equalsIgnoreCase(nombre) || est.getApellido().equalsIgnoreCase(nombre)) {
                return est;
            }
        }
        return null;
    }

    public boolean eliminar(String nombre) {
        ModeloEstudiante encontrado = buscar(nombre);
        if (encontrado != null) {
            lista.remove(encontrado);
            return true;
        }
        return false;
    }
}