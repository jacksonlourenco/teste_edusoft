package org.yourcompany.yourproject.model;

import java.util.Arrays;
import java.util.List;

public class MockData {

        public static List<Aluno> getAlunos() {
                return Arrays.asList(
                                new Aluno("102030", "João da Silva", 10, Arrays.asList(
                                                new Nota(10, 4), new Nota(8, 2), new Nota(6, 1))),
                                new Aluno("102031", "Maria Oliveira", 12, Arrays.asList(
                                                new Nota(7, 1), new Nota(9, 0), new Nota(8, 2))),
                                new Aluno("102032", "Carlos Souza", 15, Arrays.asList(
                                                new Nota(5, 3), new Nota(6, 2), new Nota(7, 1))),
                                new Aluno("102033", "Fernanda Lima", 20, Arrays.asList(
                                                new Nota(9, 0), new Nota(10, 0), new Nota(10, 0))),
                                new Aluno("102034", "Ricardo Santos", 18, Arrays.asList(
                                                new Nota(4, 6), new Nota(5, 3), new Nota(6, 4))),
                                new Aluno("102035", "Juliana Costa", 14, Arrays.asList(
                                                new Nota(8, 2), new Nota(7, 1), new Nota(9, 0))),
                                new Aluno("102036", "Pedro Henrique", 16, Arrays.asList(
                                                new Nota(6, 4), new Nota(7, 3), new Nota(8, 2))),
                                new Aluno("102037", "Ana Paula", 12, Arrays.asList(
                                                new Nota(10, 1), new Nota(9, 1), new Nota(8, 0))),
                                new Aluno("102038", "Lucas Martins", 10, Arrays.asList(
                                                new Nota(5, 2), new Nota(6, 0), new Nota(4, 0))), 
                                new Aluno("102039", "Beatriz Souza", 15, Arrays.asList(
                                                new Nota(7, 1), new Nota(8, 2), new Nota(7, 0))));

        }
}
