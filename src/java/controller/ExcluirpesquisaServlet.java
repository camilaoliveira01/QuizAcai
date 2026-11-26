package controller;

import dao.PesquisaDAO;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "ExcluirPesquisaServlet", urlPatterns = {"/ExcluirPesquisaServlet"})
public class ExcluirpesquisaServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        PesquisaDAO dao = new PesquisaDAO();
        dao.excluir(id);
        response.sendRedirect("RelatorioServlet");
    }
}