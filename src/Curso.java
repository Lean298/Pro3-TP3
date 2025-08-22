import java.util.ArrayList;
import java.util.List;

public class Curso {
    String nombre;
    String prof;
    List listaDeEstudiantes;

    public Curso(String nombre, String prof, Estudiante a) {
        this.nombre = nombre;
        this.prof = prof;
        listaDeEstudiantes = new ArrayList<>();
        listaDeEstudiantes.add(a);
    }
    public Curso(String nombre, String prof) {
        this.nombre = nombre;
        this.prof = prof;
        listaDeEstudiantes = new ArrayList<>();

    }

    void agregarEstudiante(Estudiante a){
        listaDeEstudiantes.add(a);

    }


    @Override
    public String toString() {
        return "Curso{" +
                "nombre='" + nombre + '\'' +
                ", prof='" + prof + '\'' +
                ", listaDeEstudiantes=" + listaDeEstudiantes +
                '}';
    }

    void mostrarCurso(){
        System.out.println("Nombre de curso: " + nombre);
        System.out.println("Profesor: " + prof);
        System.out.println("Cantidad de alumnos: " + listaDeEstudiantes.size());
    }
}
