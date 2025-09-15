package org.yourcompany.yourproject.model;

public class Nota {
    private double nota;
    private int faltas;

    public Nota(double nota, int faltas) {
        this.nota = nota;
        this.faltas = faltas;
    }

    public double getNota() {
        return nota;
    }

    public int getFaltas() {
        return faltas;
    }

}
