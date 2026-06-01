import java.util.ArrayList;

public class RegistroAcademico 
{
    ArrayList<Estudiante> estudiantes;
    ArrayList<Profesor> profesores;
    ArrayList<Materia> materias;

    public RegistroAcademico()
    {
        estudiantes = new ArrayList<>();
        profesores = new ArrayList<>();
        materias = new ArrayList<>();
    }

    public ArrayList<Materia> getMaterias()
    {
        return materias;
    }

    public void registrarEstudiante(Estudiante e) { estudiantes.add(e);}
    public void registrarProfesor(Profesor p) {profesores.add (p);}
    public void registrarMateria(Materia m) {materias.add(m);}

    public Estudiante buscarEstudiantePorMatricula(String matricula)
    {
        for (Estudiante e : estudiantes){
            if(e.getMatricula().equalsIgnoreCase(matricula)) return e;
        }
        return null;
    }

    public void mostrarEstudiantes()
    {
        for (Estudiante e : estudiantes) System.out.println(e);
    }

    public void mostrarMaterias()
    {
        for(Materia m : materias) System.out.println(m);
    }

    public void mostrarReportePromedios(){
        for(Estudiante e : estudiantes){
            double promedio = e.calcularPromedio();
            String estado = promedio >= 70 ? "Paso" : "Se Quemo";
            System.out.println(e + "Promedio: " + promedio + " " + estado + " " );
        }
    }

}
