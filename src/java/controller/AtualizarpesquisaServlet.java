package controller;

import dao.PesquisaDAO;
import model.Pesquisa;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "AtualizarPesquisaServlet", urlPatterns = {"/AtualizarPesquisaServlet"})
public class AtualizarpesquisaServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        Pesquisa p = new Pesquisa();
        p.setId(Integer.parseInt(request.getParameter("id")));
        p.setNomeEntrevistado(request.getParameter("nomeEntrevistado"));
        p.setQ1(Integer.parseInt(request.getParameter("q1"))); p.setQ2(Integer.parseInt(request.getParameter("q2")));
        p.setQ3(Integer.parseInt(request.getParameter("q3"))); p.setQ4(Integer.parseInt(request.getParameter("q4")));
        p.setQ5(Integer.parseInt(request.getParameter("q5"))); p.setQ6(Integer.parseInt(request.getParameter("q6")));
        p.setQ7(Integer.parseInt(request.getParameter("q7"))); p.setQ8(Integer.parseInt(request.getParameter("q8")));
        
        PesquisaDAO dao = new PesquisaDAO();
        dao.atualizar(p);
        response.sendRedirect("RelatorioServlet");
    }
}