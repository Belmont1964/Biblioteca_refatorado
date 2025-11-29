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
import java.util.ArrayList;
import java.util.List;
import util.Conexao;


/**
 *
 * @author belmo
 */
public class Livro {
    private int idLivro;
    private String titulo;
    private String autor;
    private String lugar;
    private String statusLivro;
    private String edicao;
    private int idCliente;
    private Date dataDevolucao;
    
    public Livro (int idLivro, String titulo, String autor, String edicao, String lugar, String statusLivro){
        this.idLivro = idLivro;
        this.titulo = titulo;
        this.autor = autor;
        this.edicao = edicao;
        this.lugar = lugar;  
        this.statusLivro = statusLivro;
    }
    
    public Livro (String titulo, String autor, String edicao, String lugar){
        this.titulo = titulo;
        this.autor = autor;
        this.edicao = edicao;
        this.lugar = lugar;   
    }
    
    public Livro (int idLivro){
        this.idLivro = idLivro;
    }
    
    public Livro (int idLivro, Date dataDevolucao){
        this.idLivro = idLivro;
        this.dataDevolucao = dataDevolucao;
    }
    
    public Livro (){
    }
    
    public int getIdLivro(){
        return this.idLivro;
    }
    
    public String getTitulo(){
        return this.titulo;
    }
    
    public String getAutor(){
        return this.autor;
    }
    
    public String getLugar(){
        return this.lugar;
    }
    
    public String getEdicao(){
        return this.edicao;
    }
    
    public int getLeitor(){
        return this.idCliente;
    }
    
    public String getStatusLivro(){
        return this.statusLivro;
    }
    public Date getDataDevolucao(){
        return this.dataDevolucao;
    }
    
    public void setIdLivro(int x){
        this.idLivro = x;
    }
    
    public void setTitulo(String x){
        this.titulo = x;
    }
    
    public void setAutor(String x){
        this.autor = x;
    }
    
    public void setEdicao(String x){
        this.edicao = x;
    }
    
    public void setLugar(String x){
        this.lugar = x;
    }
    
    public void setLeitor(int x){
        this.idCliente = x;
    }
    
    public void setStatusLivro(String x){
        this.statusLivro = x;
    }
    public void setDataDevolucao(Date x){
        this.dataDevolucao = x;
    }
    
    public String cadastrarLivro() {
        String sql_query = "insert into Livro (titulo, autor, edicao, lugar, statusLivro) values (?, ?, ?, ?, ?)";
        try (Connection conn = Conexao.getConnection(); PreparedStatement sql = conn.prepareStatement(sql_query)) {
            sql.setString(1, this.titulo);
            sql.setString(2, this.autor);
            sql.setString(3, this.edicao);
            sql.setString(4, this.lugar);
            sql.setString(5,"D");
            sql.executeUpdate();
            return "Livro cadastrado com sucesso!";
        }
        catch (Exception e){
            return "Falha ao cadastrar livro: " + e;
        }
    }
    
    public List<Livro> consultarPeloTitulo(String titulo) throws SQLException{
        String sql_query = "SELECT * FROM Livro WHERE UPPER(titulo) LIKE UPPER (?)";
        try (Connection conn = Conexao.getConnection(); PreparedStatement sql = conn.prepareStatement(sql_query)) {
            sql.setString(1, "%" + titulo + "%");
            ResultSet result = sql.executeQuery();
            return this.gerarLista(result);
        }
    }

    public List<Livro> consultarPeloAutor(String autor) throws SQLException{
        String sql_query = "SELECT * FROM Livro WHERE UPPER(autor) LIKE UPPER (?)";
        
        try (Connection conn = Conexao.getConnection(); PreparedStatement sql = conn.prepareStatement(sql_query)) {
            sql.setString(1, "%" + autor + "%");
            ResultSet result = sql.executeQuery();
            return this.gerarLista(result);
        }
    }
    
    public List<Livro> consultarPorTituloEAutor(String titulo, String autor) throws SQLException{
        String sql_query = "SELECT * FROM Livro WHERE UPPER(titulo) LIKE UPPER (%?%) AND UPPER(autor) LIKE UPPER (%?%)";
        try (Connection conn = Conexao.getConnection(); PreparedStatement sql = conn.prepareStatement(sql_query)) {
            sql.setString(1, "%" + titulo + "%");
            sql.setString(2, "%" + autor + "%");
            ResultSet result = sql.executeQuery();
            return this.gerarLista(result);
        }
    }
    
    public String devolucaoLivro() {
        String sql_query = "update Livro set statusLivro = ? where idLivro = ?";
        try (Connection conn = Conexao.getConnection(); PreparedStatement sql = conn.prepareStatement(sql_query)) {
            sql.setString (1,"D");
            sql.setInt(2,this.idLivro);
            sql.executeUpdate();
            return "Livro devolvido com sucesso!";
        }
        catch (Exception e){
            return "Falha ao devolver livro: " + e;
        }
    }
    
    private List<Livro> gerarLista(ResultSet result) throws SQLException {
        List<Livro> livros = new ArrayList<>();

        while (result.next()) {
            livros.add(new Livro(
                    result.getInt("idLivro"),
                    result.getString("titulo"),
                    result.getString("autor"),
                    result.getString("edicao"),
                    result.getString("lugar"),
                    result.getString("statusLivro")
            ));
        }

        return livros;
    }

    public boolean estaDisponivel() throws SQLException {
        String sql_query = "SELECT * FROM Livro WHERE idLivro = ?";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement sql = conn.prepareStatement(sql_query)) {

            sql.setInt(1, this.idLivro);
            ResultSet result = sql.executeQuery();
            if (!result.next()) {
                return false;
            }
            String status = result.getString("statusLivro");
            if ("I".equals(status)) {
                return false; 
            }
            return true; 
        }
    }
    
public boolean tornarIndisponivel() throws SQLException { 
    String sql_query = "UPDATE Livro SET statusLivro = 'I' WHERE idLivro = ?";

    try (Connection conn = Conexao.getConnection(); PreparedStatement sql = conn.prepareStatement(sql_query)) {{
        sql.setInt(1, this.idLivro);
        int linhas = sql.executeUpdate();
        return linhas > 0;
        }
    }
}

}
