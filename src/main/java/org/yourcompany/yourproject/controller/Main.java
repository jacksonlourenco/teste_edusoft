package org.yourcompany.yourproject.controller;

import org.yourcompany.yourproject.model.Aluno;
import org.yourcompany.yourproject.model.MockData;
import org.yourcompany.yourproject.service.RelatorioService;

public class Main {
    public static void main(String[] args) {
        RelatorioService relatorioService = new RelatorioService();

        for (Aluno aluno : MockData.getAlunos()) {
            System.out.println(relatorioService.gerarRelatorio(aluno));
        }

    }
}
