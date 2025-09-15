package org.yourcompany.yourproject.service;

import org.yourcompany.yourproject.model.Aluno;

public class RelatorioService {

    private AlunoService alunoService = new AlunoService();

    public String gerarRelatorio(Aluno aluno) {
        StringBuilder sb = new StringBuilder();

        sb.append("===== RELATÓRIO DO ALUNO =====\n");
        sb.append("Nome: ").append(aluno.getNome()).append("\n");
        sb.append("Código: ").append(aluno.getCod()).append("\n");
        sb.append("Total de Aulas: ").append(aluno.getTotalAulas()).append("\n");

        sb.append("Notas: ");
        aluno.getNotas().forEach(n -> sb.append("[").append(n.getNota())
                .append(" | faltas: ").append(n.getFaltas()).append("] "));
        sb.append("\n");

        double media = alunoService.calcularMedia(aluno);
        double freq = alunoService.calcularFrequencia(aluno);

        sb.append("Média: ").append(String.format("%.2f", media)).append("\n");
        sb.append("Frequência: ").append(String.format("%.2f", freq)).append("%\n");
        sb.append("Resultado Final: ").append(alunoService.resultadoFinal(aluno)).append("\n");

        return sb.toString();
    }
}
