import java.util.Scanner;
import java.util.Date;

public class Menu 
{
    private RegistroAcademico registro;
    private Scanner sc;

    public Menu()
    {
        registro = new RegistroAcademico();
        sc = new Scanner(System.in);
    }

    public void mostrarMenu()
    {
        int opcion = 0;
        do 
        {
            System.out.println("================================");
            System.out.println("  SISTEMA DE GESTION ACADEMICA  ");
            System.out.println("================================");
            System.out.println("1- Registrar Estudiante");
            System.out.println("2- Registrar Profesor");
            System.out.println("3- Registrar Materia");
            System.out.println("4- Asignar Materia A Estudiante");
            System.out.println("5- Registrar Calificacion");
            System.out.println("6- Buscar Estudiante");
            System.out.println("7- Mostrar Estudiantes");
            System.out.println("8- Mostrar Materias");
            System.out.println("9- Mostrar Reporte De Promedios");
            System.out.println("10- Salir");
            System.out.println(" Seleccione Una Opcion Para Continuar o Salir");
            
            try{
                opcion = sc.nextInt();
                sc.nextLine();

            } catch (Exception e) {
                System.out.println(" Entrada No Valida (Numeros Solamente");
                sc.nextLine();
                continue;
            }


            switch (opcion) 
            {
                case 1 : registrarEstudiante();
                break;
                case 2 : registrarProfesor();
                break;
                case 3 : registrarMateria();
                break;
                case 4 : asignarMateria();
                break;
                case 5 : registrarCalificacion();
                break;
                case 6 : buscarEstudiantes();
                break;
                case 7 : registro.mostrarEstudiantes();
                break;
                case 8 : registro.mostrarMaterias();
                break;
                case 9 : registro.mostrarReportePromedios();
                break;
                case 10 : System.out.println();
                break;

            }
        } while (opcion != 10);
    }


    private void registrarEstudiante()
    {
        try{
            System.out.println("Ingrese Matricula: ");
            String matricula = sc.nextLine();
            System.out.print("Ingrese Nombre: ");
            String nombre = sc.nextLine();
            System.out.println("Ingrese apellido: ");
            String apellido = sc.nextLine();
            System.out.println("Ingrese Edad");
            int edad = sc.nextInt();
            sc.nextLine();
            System.out.println("Ingrese Carrera");
            String carrera = sc.nextLine();

            Date fecha = new Date();
            Estudiante e = new Estudiante(matricula, nombre, apellido, edad, carrera, fecha);
            registro.registrarEstudiante(e);
            System.out.println("Estudiante Registrado");
            limpiarPantalla();

        } catch (Exception ex){
            System.out.println("Error Al Registrar Estudiante");
            sc.nextLine();
        }
    }


    private void registrarProfesor()
    {
        System.out.println("Ingrese codigo: ");
        String codigo = sc.nextLine();
        System.out.println("Ingrese Nombre: ");
        String nombre = sc.nextLine();
        System.out.println("Ingrese Apellido: ");
        String apellido = sc.nextLine();
        System.out.println("Ingrese Especialidad");
        String especialidad = sc.nextLine();

        Profesor p = new Profesor(codigo, nombre, apellido, especialidad);
        registro.registrarProfesor(p);
        System.out.println("Profesor Registrado Correctamente");
        limpiarPantalla();
    }

    private void registrarMateria()
    {
        try
        {
            System.out.print("Ingrese Codigo: ");
            String codigo = sc.nextLine();
            System.out.println("Ingrese Nombre De La Materia: ");
            String nombre = sc.nextLine();
            System.out.println("Ingrese Creditos: ");
            int creditos = sc.nextInt();
            sc.nextLine();

            Materia m = new Materia(codigo, nombre, creditos);
            registro.registrarMateria(m);
            

            System.out.println("Materoa Registrada Correctamente");
            limpiarPantalla();

        }catch (Exception ex) {
            System.out.println("Error No Se Pudo Registrar Materia");
            sc.nextLine();
        }
    }


    private void asignarMateria()
    {
        System.out.println("Ingrese Matricula Del Estudiante");
        String matricula = sc.nextLine();
        Estudiante e = registro.buscarEstudiantePorMatricula(matricula);

        if(e == null){
            System.out.println("Estudiante No Encontrado");
            return;
        }

        registro.mostrarMaterias();
        System.out.println("Ingrese Codigo De La Materia A Asignar: ");
        String codigo = sc.nextLine();

        Materia materia = null;
        for(Materia m : registro.getMaterias()){
            if(m.getCodigo().equalsIgnoreCase(codigo)){
                materia = m;
                break;
            }
        }

        if(materia != null){
            e.asignarMateria(materia);
            System.out.println("Materia Asignada Correctamente");
            limpiarPantalla();
        }else{
            System.out.println("Materia No encontrada");
        }
    }


    public void registrarCalificacion()
    {
        System.out.println("Ingrese Matricula Del Estudiante: ");
        String matricula = sc.nextLine();
        Estudiante e = registro.buscarEstudiantePorMatricula(matricula);

        if (e == null){
            System.out.println("Estudiante No encontrado");
            return;
        }

        System.out.println("Ingrese Codigo De La Materia: ");
        String codigo = sc.nextLine();

        Materia materia = null;
        for(Materia m: e.getMaterias()){
            if(m.getCodigo().equalsIgnoreCase(codigo)){
                materia = m;
                break;
            }
        }

        if( materia == null ){
            System.out.println("El Estudiante no tiene materia asignada");
            return;
        }

        try
        {
            System.out.println("Ingrese nota: ");
            double nota = sc.nextDouble();
            sc.nextLine();

            Calificacion c = new Calificacion();
            e.registrarCalificacion(c);
            System.out.println("Calificacion Registrada Correctamente: ");
            limpiarPantalla();

        } catch(Exception ex){
            System.out.println("Error La Nota Debe ser Numerica");
            sc.nextLine();
        }
    }

    private void buscarEstudiantes(){
        System.out.println("Ingrese Matricula a buscar: ");
        String matricula = sc.nextLine();
        Estudiante e = registro.buscarEstudiantePorMatricula(matricula);

        if(e != null){
            System.out.println("Estudiante Encontrado: " + e);
        }else {
            System.out.println("Estudiante No Encontrado");
        }
    }

    private void limpiarPantalla(){
        for(int i = 0; i < 40; i++){
            System.out.println();
        }
    }
}
