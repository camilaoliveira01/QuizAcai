package controller;

import dao.PesquisaDAO;
import model.Pesquisa;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "CadastrarPesquisaServlet", urlPatterns = {"/CadastrarPesquisaServlet"})
public class CadastrarPesquisaServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");
        
        try {
            String nome = request.getParameter("nomeEntrevistado");
            int q1 = Integer.parseInt(request.getParameter("q1"));
            int q2 = Integer.parseInt(request.getParameter("q2"));
            int q3 = Integer.parseInt(request.getParameter("q3"));
            int q4 = Integer.parseInt(request.getParameter("q4"));
            int q5 = Integer.parseInt(request.getParameter("q5"));
            int q6 = Integer.parseInt(request.getParameter("q6"));
            int q7 = Integer.parseInt(request.getParameter("q7"));
            int q8 = Integer.parseInt(request.getParameter("q8"));
            
            Pesquisa p = new Pesquisa();
            p.setNomeEntrevistado(nome);
            p.setQ1(q1); p.setQ2(q2); p.setQ3(q3); p.setQ4(q4);
            p.setQ5(q5); p.setQ6(q6); p.setQ7(q7); p.setQ8(q8);
            
            PesquisaDAO dao = new PesquisaDAO();
            dao.cadastrar(p);
            
            response.setContentType("text/html;charset=UTF-8");
            try (PrintWriter out = response.getWriter()) {
                out.println("<!DOCTYPE html>");
                out.println("<html><head><title>Sucesso!</title>");
                out.println("<style>body { font-family: sans-serif; text-align: center; margin-top: 50px; background-color: #f3e5f5; color: #4a148c; }</style>");
                out.println("</head><body>");
                out.println("<h1>🎉 Sucesso! 🎉</h1>");
                out.println("<h2>O teu copo de açaí perfeito foi registado na base de dados!</h2>");
                out.println("<br><a href='index.html' style='padding: 10px 20px; background-color: #7b1fa2; color: white; text-decoration: none; border-radius: 5px;'>Voltar ao Quiz</a>");
                out.println("</body></html>");
            }
            
        } catch (Exception e) {
            response.setContentType("text/html;charset=UTF-8");
            response.getWriter().println("<h1>Ocorreu um erro: " + e.getMessage() + "</h1>");
        }
    }
}