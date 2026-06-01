public class Materia 
{
    private String codigo;
    private String nombre;
    private int creditos;

    public Materia(String codigo, String nombre, int creditos)
    {
        this.codigo = codigo;
        this.nombre = nombre;
        this.creditos = creditos;
    }

    public String getCodigo() {return codigo;}
    public String getNombre() {return nombre;}

    @Override
    public String toString(){
        return codigo + " - " + nombre + " - " + creditos + " - ";
    }
    
}