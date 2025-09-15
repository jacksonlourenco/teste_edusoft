<%@ page import="java.util.List" %>
<%@ page import="org.yourcompany.yourproject.model.Aluno" %>
<%@ page import="org.yourcompany.yourproject.service.AlunoService" %>

<html>
<head>
    <title>Relatorio de Alunos</title>
</head>
<body>
    <h2>Relatorio de Alunos</h2>

    <%
        List<Aluno> alunos = (List<Aluno>) request.getAttribute("alunos");
        AlunoService service = new AlunoService();
    %>

    <table border="1" cellpadding="5">
        <tr>
            <th>Codigo</th>
            <th>Nome</th>
            <th>Total Aulas</th>
            <th>Notas</th>
            <th>Media</th>
            <th>Frequencia</th>
            <th>Resultado</th>
        </tr>

        <% for (Aluno aluno : alunos) { %>
            <tr>
                <td><%= aluno.getCod() %></td>
                <td><%= aluno.getNome() %></td>
                <td><%= aluno.getTotalAulas() %></td>
                <td>
                    <% for (org.yourcompany.yourproject.model.Nota n : aluno.getNotas()) { %>
                        <%= n.getNota() %> (faltas: <%= n.getFaltas() %>)<br>
                    <% } %>
                </td>
                <td><%= String.format("%.2f", service.calcularMedia(aluno)) %></td>
                <td><%= String.format("%.2f", service.calcularFrequencia(aluno)) %></td>
                <td><%= service.resultadoFinal(aluno) %></td>
            </tr>
        <% } %>
    </table>
</body>
</html>
