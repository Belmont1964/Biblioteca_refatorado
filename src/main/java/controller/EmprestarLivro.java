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
import model.Cliente;
import model.Emprestimo;
import model.Livro;

/**
 *
 * @author vinic
 */
@WebServlet(name = "EmprestarLivro", urlPatterns = {"/EmprestarLivro"})
public class EmprestarLivro extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String cpf = request.getParameter("cpf");
        int idLivroEmp = Integer.parseInt(request.getParameter("idLivro"));
        
        String resultado;
        if (cpf != null && !cpf.isEmpty()){
            Cliente cliente = new Cliente(cpf);
            try{
                Livro livro = new Livro(idLivroEmp);
                int idCliente = cliente.existe();
                if (!livro.estaDisponivel()){
                    resultado = "Livro indisponível!";
                }
                else if (idCliente == -1){
                    resultado = "Usuário incorreto ou inixistente.";
                }
                else{
                    Emprestimo emprestimo = new Emprestimo(idCliente, idLivroEmp);
                    resultado = emprestimo.realizarEmprestimo();
                    livro.tornarIndisponivel();
                }
            }
            catch (Exception e) {
                resultado = "Erro: " + e;
            }
        }
        else{
            resultado = "CPF vazio!";
        }
        request.setAttribute("resultado", resultado);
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
        return "Short description";
    }// </editor-fold>

}
