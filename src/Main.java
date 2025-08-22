import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Persona lean = new Persona("Leandro", 22);
        System.out.println(lean);

        System.out.println("----------------------------------------------");

        Estudiante Luciana = new Estudiante("Luciana", 20, "Pastelería");
        System.out.println(Luciana);

        Estudiante Aixa = new Estudiante("Aixa", 25, "Chef");
        System.out.println(Aixa);

        Estudiante Cinthia = new Estudiante("Cinthia", 30, "Diseño");
        System.out.println(Cinthia);

        List<Estudiante> lista = new ArrayList<>();

        lista.add(Luciana);
        lista.add(Aixa);
        lista.add(Cinthia);

        System.out.println("-----------------------------");
        System.out.println(lista);
        System.out.println("-----------------------------");


        Curso primero = new Curso("Programación", "Lean");

        primero.mostrarCurso();

        primero.agregarEstudiante(Cinthia);
        primero.agregarEstudiante(Aixa);
        primero.agregarEstudiante(Luciana);
        primero.mostrarCurso();

    }}