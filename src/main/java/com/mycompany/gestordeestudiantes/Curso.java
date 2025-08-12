package com.mycompany.gestordeestudiantes;

import java.util.ArrayList;
import java.util.List;

public class Curso {
    public String nombre;
    public String codigo;
    private List<Estudiante> estudiantes;

    public Curso(String nombre, String codigo) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.estudiantes = new ArrayList<>();
    }

    public void agregarEstudiante(Estudiante estudiante) {
        estudiantes.add(estudiante);
    }
    
    public double calcularPromedioGeneral() {
        if (estudiantes.isEmpty()) {
            return 0.0;
        }
        double sumaPromedios = 0;
        for (Estudiante est : estudiantes) {
            sumaPromedios += est.promedio;
        }
        return sumaPromedios / estudiantes.size();
    }
}