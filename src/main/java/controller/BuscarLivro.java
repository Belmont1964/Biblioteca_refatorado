/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import jakarta.servlet.RequestDispatcher;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Livro;

/**
 *
 * @author vinic
 */
@WebServlet(name = "BuscarLivro", urlPatterns = {"/BuscarLivro"})
public class BuscarLivro extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String titulo = request.getParameter("book");
        String autor = request.getParameter("author");
        
        String resultado = "Consulta realizada";
        Livro livro = new Livro();
        List <Livro> livros = new ArrayList<>();
        if ("".equals(titulo) && "".equals(autor)){
            resultado = "CONSULTA INVÁLIDA";
        }
        else {
            try{
                if ("".equals(autor)){
                    livros = livro.consultarPeloTitulo(titulo);
                }
                else if("".equals(titulo)){
                    livros = livro.consultarPeloAutor(autor);
                }
                else {
                    livros = livro.consultarPorTituloEAutor(titulo, autor);
                }

            }
            catch (Exception e){
                resultado = "Erro: " + e;
            }
        }
        request.setAttribute("livros", livros);
        request.setAttribute("resultado", resultado);
        RequestDispatcher dispatcher = request.getRequestDispatcher("index.jsp");
        dispatcher.forward(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>
}
