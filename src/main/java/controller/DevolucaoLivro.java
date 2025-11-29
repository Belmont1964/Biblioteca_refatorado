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
import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import model.Emprestimo;
import model.Livro;

/**
 *
 * @author vinic
 */
@WebServlet(name = "DevolucaoLivro", urlPatterns = {"/DevolucaoLivro"})
public class DevolucaoLivro extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int idLivro = Integer.parseInt(request.getParameter("idLivro"));
        int idCliente = Integer.parseInt(request.getParameter("idCliente"));
        String dataEmpStr = request.getParameter("dataEmp");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate dataEmpLocal = LocalDate.parse(dataEmpStr, formatter);
        Date dataEmp = Date.valueOf(dataEmpLocal);
        LocalDate now = LocalDate.now();
        Date dataDevolucao = Date.valueOf(now);

        long diasAtraso = ChronoUnit.DAYS.between(dataEmpLocal, now);

        double multa = 0.0;               
        if (diasAtraso > 7){
            multa = (diasAtraso - 7) * 20.0;
            String msg = "VOCÊ TEM UMA MULTA DE: R$"+multa;
            request.setAttribute("msg",msg);
        }
        
        Livro livro = new Livro(idLivro, dataDevolucao);
        livro.devolucaoLivro(); 
        Emprestimo emprestimo = new Emprestimo(idCliente, idLivro, dataEmp, dataDevolucao, multa);
        String resultado = emprestimo.realizarDevolucao();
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
