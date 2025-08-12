package com.mycompany.gestordeestudiantes;

public class GestordeEstudiantes {
    public static void main(String[] args) {
        // Crear un curso
        Curso cursoProgramacion = new Curso("Programación Orientada a Objetos", "POO101");

        // Crear estudiantes
        Estudiante est1 = new Estudiante("Ana Lopez", "1001", 9.5);
        Estudiante est2 = new Estudiante("Luis Garcia", "1002", 8.0);
        Estudiante est3 = new Estudiante("Maria Perez", "1003", 7.8);

        // Relacionar estudiantes al curso
        cursoProgramacion.agregarEstudiante(est1);
        cursoProgramacion.agregarEstudiante(est2);
        cursoProgramacion.agregarEstudiante(est3);

        // Mostrar el promedio general del curso
        double promedioCurso = cursoProgramacion.calcularPromedioGeneral();
        System.out.println("El promedio general del curso " + cursoProgramacion.nombre + " es: " + promedioCurso);

        // Mostrar la cuenta total de estudiantes
        System.out.println("Total de estudiantes registrados: " + Estudiante.contadorEstudiantes);
    }
}