package org.example;

import org.example.excepciones.NotaInvalidaException;

import java.util.Objects;

public class Estudiante extends Persona implements Comparable<Estudiante> {
    private Double nota;

    public Estudiante(Integer DNI, String nombre, String contacto, Double nota) {
        super(DNI, nombre, contacto);
        if(DNI == null) throw new IllegalArgumentException("El dni es un dato obligatorio. ");
        this.nota = nota;
    }



    @Override
    public void actualizarInfo(String info) {

    }

    public Double getNota() {
        return nota;
    }

    public void setNota(Double nota) {
        if( nota > 10 || nota < 1) throw new NotaInvalidaException("Debe ingresar un n° del 1 al 10.");
        this.nota = nota;
    }


    @Override
    public int compareTo(Estudiante o) {
        return Double.compare(this.nota,o.nota) ;
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Estudiante that = (Estudiante) o;
        return Objects.equals(this.getDNI(), that.getDNI());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(this.getDNI());
    }

    @Override
    public String toString() {
        return "Estudiante{" +
                "nota=" + nota +
                "} " + super.toString();
    }
}
