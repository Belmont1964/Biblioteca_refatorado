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
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Cliente;
import model.Emprestimo;

/**
 *
 * @author vinic
 */
@WebServlet(name = "getHistorico", urlPatterns = {"/getHistorico"})
public class getHistorico extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String cpf = request.getParameter ("cpf");
        
        String resultado;
        List<Emprestimo> emprestimos = new ArrayList<>();
        if (cpf != null && !cpf.isEmpty()){
            Cliente cliente = new Cliente(cpf);
            try{
                int idCliente = cliente.existe();
                if (idCliente == -1){
                    resultado = "CPF não existe.";
                }
                else {                   
                    Emprestimo emprestimo = new Emprestimo(idCliente);
                    emprestimos = emprestimo.getHistorico();
                    resultado = "Emprestimos consultados!";
                }
            }
            catch (SQLException e){
                resultado = "Erro: " + e;
            }
        }
        else {
            resultado = "CPF vazio!";
        }
        
        request.setAttribute ("emprestimos", emprestimos);
        request.setAttribute("resultado", resultado);
        RequestDispatcher dispatcher = request.getRequestDispatcher("index.jsp");
        dispatcher.forward(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
