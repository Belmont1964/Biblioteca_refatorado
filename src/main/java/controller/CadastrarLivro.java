/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import jakarta.servlet.RequestDispatcher;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Livro;

/**
 *
 * @author vinic
 */
@WebServlet(name = "CadastrarLivro", urlPatterns = {"/CadastrarLivro"})
public class CadastrarLivro extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String titulo = request.getParameter("titulo");
        String autor = request.getParameter("autor");
        String edicao = request.getParameter("edicao");
        String c = request.getParameter("c");
        String p = request.getParameter("p");
        String e = request.getParameter("e");
        String lugar = "c"+c+"-p"+p+"-e"+e;

        String resultado;
        if(titulo == null || autor ==null || titulo.trim().isEmpty() || autor.trim().isEmpty()){
            resultado = "Título e autor não podem ser nulos";
        }
        else {                                 
            Livro livro = new Livro(titulo, autor, edicao, lugar);
            resultado = livro.cadastrarLivro();
        }
        request.setAttribute("resultado",resultado);
        RequestDispatcher dispatcher = request.getRequestDispatcher("index.jsp");
        dispatcher.forward(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Cadastra Livro";
    }// </editor-fold>

}
