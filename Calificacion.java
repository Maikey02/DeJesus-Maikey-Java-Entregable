public class Calificacion 
{
    private Materia materia;
    private double nota;
    
    public Calificacion()
    {
        this.materia = materia;
        this.nota = nota;
    }

    public double getNota()
    {
        return nota;
    }

    @Override
    public String toString(){
        return materia.getNombre() + ": " + nota;
    }
}
