package controller;

import dao.PesquisaDAO;
import model.Pesquisa;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "BuscarPesquisaServlet", urlPatterns = {"/BuscarPesquisaServlet"})
public class BuscarPesquisaServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        PesquisaDAO dao = new PesquisaDAO();
        Pesquisa p = dao.buscarPorId(id);
        request.setAttribute("pesquisa", p);
        request.getRequestDispatcher("editar.jsp").forward(request, response);
    }
}