package org.example;

import java.util.List;

public class Docente extends Persona {

    private List<String> materias;

    public Docente(Integer DNI, String nombre, String contacto,
                   List<String> materias) {
        super(DNI, nombre, contacto);
        this.materias = materias;
    }
    @Override
    public void actualizarInfo(String info) {
        System.out.println("cambia la info del docente.");
    }


}
