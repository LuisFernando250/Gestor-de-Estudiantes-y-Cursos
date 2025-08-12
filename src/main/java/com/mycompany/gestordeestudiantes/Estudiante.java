package com.mycompany.gestordeestudiantes;

public class Estudiante {
    public String nombre;
    public String matricula;
    public double promedio;
    public static int contadorEstudiantes = 0;

    public Estudiante(String nombre, String matricula, double promedio) {
        this.nombre = nombre;
        this.matricula = matricula;
        this.promedio = promedio;
        contadorEstudiantes++;
    }
}