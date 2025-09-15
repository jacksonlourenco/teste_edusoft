package org.yourcompany.yourproject.model;

import java.util.List;

public class Aluno {
    private String cod;
    private String nome;
    private Integer totalAulas;
    private List<Nota> notas;

    public Aluno(String cod, String nome, Integer totalAulas, List<Nota> notas) {
        this.cod = cod;
        this.nome = nome;
        this.notas = notas;
        this.totalAulas = totalAulas;
    }

    public String getCod() {
        return cod;
    }

    public String getNome() {
        return nome;
    }

    public Integer getTotalAulas() {
        return totalAulas;
    }

    public List<Nota> getNotas() {
        return notas;
    }

    
}
