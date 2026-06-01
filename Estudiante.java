
import java.util.ArrayList;
import java.util.Date;

public class Estudiante 
{
    private String matricula;
    private String nombre;
    private String apellido;
    private int edad;
    private String carrera;
    private Date fechaInscripcion;
    private ArrayList<Materia> materias;
    private ArrayList<Calificacion> calificaciones;

    public Estudiante(String matricula, String nombre, String apellido, int edad, String carrera, Date fechaInscripcion)
    {
        this.matricula = matricula;
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.carrera = carrera;
        this.fechaInscripcion = fechaInscripcion;
        this.materias = new ArrayList<>();
        this.calificaciones = new ArrayList<>();
    }

    public String getMatricula() {return matricula;}
    public String getNombre() {return nombre;}
    public ArrayList<Materia> getMaterias() {return materias;}
    public ArrayList <Calificacion> getCalificaciones() {return calificaciones;}

    public void asignarMateria(Materia materia) { materias.add(materia);}
    public void registrarCalificacion(Calificacion calificacion) {calificaciones.add(calificacion);}


    public double calcularPromedio()
    {
        if(calificaciones.isEmpty()) return 0;
        double suma = 0;
        for( Calificacion c : calificaciones) suma += c.getNota();
        return suma / calificaciones.size();
    }

    @Override
    public String toString()
    {
        return matricula + " - " + nombre + " - " + apellido + " - " + carrera + " - ";
    }

}
