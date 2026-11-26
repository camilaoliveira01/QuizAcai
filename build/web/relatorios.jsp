<%@page import="model.Pesquisa"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Relatórios - Universo do Açaí</title>
    <style>
        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background-color: #f3e5f5; color: #333; padding: 20px; }
        .container { max-width: 900px; margin: 0 auto; background: white; padding: 30px; border-radius: 12px; box-shadow: 0 4px 15px rgba(0,0,0,0.1); }
        h1, h2 { text-align: center; color: #4a148c; }
        table { width: 100%; border-collapse: collapse; margin-bottom: 40px; }
        th, td { padding: 10px; text-align: center; border: 1px solid #ce93d8; }
        th { background-color: #7b1fa2; color: white; }
        .questao-box { background: #faf5ff; border: 1px solid #e1bee7; padding: 15px; margin-bottom: 15px; border-radius: 8px; }
        .questao-box h3 { margin-top: 0; color: #7b1fa2; }
        .btn-voltar { display: block; width: 200px; margin: 30px auto 0; padding: 12px; text-align: center; background-color: #7b1fa2; color: white; text-decoration: none; border-radius: 6px; font-weight: bold; }
    </style>
</head>
<body>
    <div class="container">
        <h1>📊 Relatórios do Sistema</h1>
        
        <%
            List<Pesquisa> lista = (List<Pesquisa>) request.getAttribute("listaPesquisas");
            Integer total = (Integer) request.getAttribute("total");
            int[][] contagem = (int[][]) request.getAttribute("contagem");
        %>

        <!-- RELATÓRIO 1 -->
 <!-- RELATÓRIO 1 -->
        <h2>Relatório 1: Respostas por Usuário</h2>
        <table>
            <tr>
                <th>Nome do Entrevistado</th>
                <th>Q1</th><th>Q2</th><th>Q3</th><th>Q4</th><th>Q5</th><th>Q6</th><th>Q7</th><th>Q8</th>
                <th>Ações</th>
            </tr>
            <% if (lista != null) { 
                for (Pesquisa p : lista) { %>
            <tr>
                <td><%= p.getNomeEntrevistado() %></td>
                <td><%= p.getQ1() %></td><td><%= p.getQ2() %></td><td><%= p.getQ3() %></td><td><%= p.getQ4() %></td>
                <td><%= p.getQ5() %></td><td><%= p.getQ6() %></td><td><%= p.getQ7() %></td><td><%= p.getQ8() %></td>
                <td style="white-space: nowrap;">
                    <a href="BuscarPesquisaServlet?id=<%= p.getId() %>" style="color: #1976d2; font-weight: bold; text-decoration: none;">✏️ Editar</a> | 
                    <a href="ExcluirPesquisaServlet?id=<%= p.getId() %>" onclick="return confirm('Queres mesmo excluir os dados de <%= p.getNomeEntrevistado() %>?');" style="color: #d32f2f; font-weight: bold; text-decoration: none;">❌ Excluir</a>
                </td>
            </tr>
            <% } } %>
        </table>
        <hr style="border: 1px solid #e1bee7; margin-bottom: 30px;">

        <!-- RELATÓRIO 2 -->
        <h2>Relatório 2: Resumo e Percentuais</h2>
        <h3 style="text-align: center; color: #333;">Total de Entrevistados: <%= total %></h3>
        
        <% if (total != null && total > 0) { 
            for (int i = 0; i < 8; i++) { %>
                <div class="questao-box">
                    <h3>Questão <%= (i+1) %></h3>
                    <ul style="list-style-type: none; padding-left: 0;">
                        <% for (int j = 0; j < 4; j++) { 
                            double percentual = (contagem[i][j] * 100.0) / total;
                        %>
                            <li style="margin-bottom: 8px;">
                                <strong>Opção <%= (j+1) %>:</strong> <%= String.format("%.1f", percentual) %>% 
                                <span style="color: #666; font-size: 0.9em;">(<%= contagem[i][j] %> votos)</span>
                            </li>
                        <% } %>
                    </ul>
                </div>
        <% } } %>

        <a href="index.html" class="btn-voltar">Voltar à Página Principal</a>
    </div>
</body>
</html>