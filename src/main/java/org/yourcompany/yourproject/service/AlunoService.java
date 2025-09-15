package org.yourcompany.yourproject.service;

import org.yourcompany.yourproject.model.Aluno;

public class AlunoService {

    public double calcularMedia(Aluno aluno) {
        return aluno.getNotas().stream()
                .mapToDouble(n -> n.getNota())
                .average().orElse(0.0);
    }

    public double calcularFrequencia(Aluno aluno) {
        int totalFaltas = aluno.getNotas().stream()
                .mapToInt(n -> n.getFaltas())
                .sum();
                return 100 - ((100.0 * totalFaltas) / aluno.getTotalAulas());
    }

    public String resultadoFinal(Aluno aluno) {
        double media = calcularMedia(aluno);
        double frequencia = calcularFrequencia(aluno);

        if(frequencia < 70) {
            return "Reprovado por falta";
        } else if (media >= 7) {
            return "Aprovado";
        } else {
            return "Reprovado por média";
        }
    }
}
