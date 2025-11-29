/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import util.Conexao;

/**
 *
 * @author belmo
 */
public class Emprestimo {
    private String titulo;
    private String autor;
    private int idCliente;
    private int idLivro;
    private Date dataEmp;
    private Date dataDev;
    private double multa;
    
    public Emprestimo (int idCliente, int idLivro, String titulo, String autor, Date dataEmp, Date dataDev, double multa){
        this.idCliente = idCliente; 
        this.idLivro = idLivro;
        this.titulo = titulo;
        this.autor = autor;
        this.dataEmp = dataEmp;
        this.dataDev = dataDev;
        this.multa = multa;
    }
    
    public Emprestimo (int idCliente, int idLivro, Date dataEmp, Date dataDev, double multa){
        this.idCliente = idCliente;
        this.idLivro = idLivro;
        this.dataEmp =  dataEmp;
        this.dataDev = dataDev;
        this.multa = multa;
    }
    
    public Emprestimo (int idCliente, int idLivro){
        this.idCliente = idCliente;
        this.idLivro = idLivro;
        LocalDate now = LocalDate.now();
        this.dataEmp =  Date.valueOf(now);
    }

    public Emprestimo (int idCliente){
        this.idCliente = idCliente;
    }
    
    public Emprestimo (){
    }
    
    public String getTitulo(){
        return this.titulo;
    }
    public String getAutor(){
        return this.autor;
    } 
    public int getIdLivro() {
        return this.idLivro;
    }
    public int getIdCliente() {
        return this.idCliente;
    }
    public Date getDataEmp(){
        return this.dataEmp;
    }
    public Date getDataDev(){
        return this.dataDev;
    }
    public double getMulta(){
        return this.multa;
    }
    
    public String realizarEmprestimo() {
        String resultado;
        LocalDate now = LocalDate.now();
        Date hoje = java.sql.Date.valueOf(now);
        String sql_query = "insert into Emprestimo (idCliente, idLivro, dataEmp, dataDev, multa) values (?,?,?,?,?)";
        try (Connection conn = Conexao.getConnection(); PreparedStatement sql = conn.prepareStatement(sql_query)) {
            sql.setInt(1, this.idCliente);
            sql.setInt(2,this.idLivro);
            sql.setDate(3, hoje);
            sql.setDate(4, null);
            sql.setDouble(5, 0.0);
            sql.executeUpdate();
            resultado = "Livro emprestado com sucesso!";
        }
        catch (Exception e) {
            resultado = "Erro ao emprestar livro: " + e;
        }
        return resultado;
    }
    
    public List<Emprestimo> getHistorico() throws SQLException {
        String sql_query = "select l.titulo, l.autor, e.idCliente, e.idLivro, e.dataEmp, e.dataDev, e.multa from Emprestimo e join Livro l on e.idLivro = l.idLivro where e.idCliente = ? order by e.dataEmp DESC";
        try (Connection conn = Conexao.getConnection(); PreparedStatement sql = conn.prepareStatement(sql_query)) {
            sql.setInt(1, this.idCliente);
            ResultSet result = sql.executeQuery();
            List<Emprestimo> emprestimos = new ArrayList<>();
            if (result.next()){
                do{
                   emprestimos.add(new Emprestimo(
                           result.getInt("idCliente"),
                           result.getInt("idLivro"),
                           result.getString("titulo"),
                           result.getString("autor"),
                           result.getDate("dataEmp"),
                           result.getDate("dataDev"),
                           result.getDouble("multa")
                   ));                                       
                }while (result.next());
            }
            return emprestimos;

        }
    }
    
    public String realizarDevolucao() {
        String resultado;
        String sql_query = "update emprestimo set dataDev = ?, multa = ? where idcliente = ? and idLivro = ?";
        try (Connection conn = Conexao.getConnection(); PreparedStatement sql = conn.prepareStatement(sql_query)) {
            sql.setDate(1, this.dataDev);
            sql.setDouble(2, this.multa);
            sql.setInt (3, this.idCliente);
            sql.setInt (4,this.idLivro);
            sql.executeUpdate();
            resultado = "Livro devolvido com sucesso!";
        }
        catch (Exception e) {
            resultado = "Erro ao devolver livro: " + e;
        }
        return resultado;
    }
    
}