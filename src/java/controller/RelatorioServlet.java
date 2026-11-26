package controller;

import dao.PesquisaDAO;
import model.Pesquisa;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "RelatorioServlet", urlPatterns = {"/RelatorioServlet"})
public class RelatorioServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        PesquisaDAO dao = new PesquisaDAO();
        List<Pesquisa> lista = dao.listarTodas();
        
        int total = lista.size();
        // Matriz para contar os votos: 8 questões x 4 opções
        int[][] contagem = new int[8][4]; 
        
        for (Pesquisa p : lista) {
            contagem[0][p.getQ1() - 1]++;
            contagem[1][p.getQ2() - 1]++;
            contagem[2][p.getQ3() - 1]++;
            contagem[3][p.getQ4() - 1]++;
            contagem[4][p.getQ5() - 1]++;
            contagem[5][p.getQ6() - 1]++;
            contagem[6][p.getQ7() - 1]++;
            contagem[7][p.getQ8() - 1]++;
        }
        
        // Enviar os resultados para a página visual
        request.setAttribute("listaPesquisas", lista);
        request.setAttribute("total", total);
        request.setAttribute("contagem", contagem);
        
        request.getRequestDispatcher("relatorios.jsp").forward(request, response);
    }
}