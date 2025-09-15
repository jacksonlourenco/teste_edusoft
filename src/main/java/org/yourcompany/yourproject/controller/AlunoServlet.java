package org.yourcompany.yourproject.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.yourcompany.yourproject.model.Aluno;
import org.yourcompany.yourproject.model.MockData;
import org.yourcompany.yourproject.service.AlunoService;

@WebServlet("/alunos")
public class AlunoServlet extends HttpServlet {

    private AlunoService alunoService = new AlunoService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Aluno> alunos = MockData.getAlunos();

        request.setAttribute("alunos", alunos);

        request.getRequestDispatcher("relatorio.jsp").forward(request, response);
    }
}
