
public class ModeloEstudiante {
	 private String nombre;
	    private String apellido;
	    private String fechaNacimiento;
	    private String curso;

	    public ModeloEstudiante(String nombre, String apellido, String fechaNacimiento, String curso) {
	        this.nombre = nombre;
	        this.apellido = apellido;
	        this.fechaNacimiento = fechaNacimiento;
	        this.curso = curso;
	    }

	    public String getNombre() { return nombre; }
	    public String getApellido() { return apellido; }
	    public String getFechaNacimiento() { return fechaNacimiento; }
	    public String getCurso() { return curso; }

	    @Override
	    public String toString() {
	        return nombre + " " + apellido + " | Nacimiento: " + fechaNacimiento + " | Curso: " + curso;
	    }
	}
