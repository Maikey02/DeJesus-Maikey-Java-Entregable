public class Profesor
{
    private String codigo;
    private String nombre;
    private String apellido;
    private String especialidad;

    public Profesor(String codigo, String nombre, String apellido, String especialidad)
    {
        this.codigo = codigo;
        this.nombre = nombre;
        this.apellido = apellido;
        this.especialidad = especialidad;
    }

    @Override
    public String toString()
    {
        return codigo + " - " + " " + apellido + " (" + especialidad + ")";
    }
}
