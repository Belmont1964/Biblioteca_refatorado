/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import util.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;



/**
 *
 * @author belmo
 */

public class Cliente {
    private int idCliente;
    private String nome;
    private String cpf;
    private String tel;
    private String ddd;
    private String email;
    private String senha;

    public Cliente (String nome, String cpf, String ddd, String tel, String email, String senha ){
        this.nome = nome;
        this.cpf = cpf;
        this.ddd = ddd;
        this.tel = tel;
        this.email = email;
        this.senha = senha;
    }
    
    public Cliente (String cpf){
        this.cpf = cpf;
    }
    
    public int idCliente (){
        return this.idCliente;
    }
    
    public String getNome(){
        return this.nome;
    }
    
    public String getCpf(){
        return this.cpf;
    }
    
    public String getTelefone(){
        return this.tel;
    }
    
    public String getDdd(){
        return this.ddd;
    }
    
    public String getEmail(){
        return this.email;
    }
    
    public String getSenha(){
        return this.senha;
    }

    public String salvar() {
        String sql_query = "insert into Cliente (nome, cpf, ddd, tel, email, senha) values (?,?,?,?,?,?)";
        try (Connection conn = Conexao.getConnection(); PreparedStatement sql = conn.prepareStatement(sql_query)) {
            sql.setString(1, this.nome);
            sql.setString(2, this.cpf);
            sql.setString(3, this.ddd);
            sql.setString(4, this.tel);
            sql.setString(5, this.email);
            sql.setString(6, this.senha);
            sql.executeUpdate();
            return "Cliente adicionado com sucesso!";
        }
        catch (SQLException e) {
            if (e.getErrorCode() == 30000){
                return "CPF JÁ CADASTRADO";
            }
            else{
                return "erro "+e.getErrorCode();
            }

        }
    }
    
    public int existe() throws SQLException {
        String sql_query = "SELECT idCliente FROM Cliente WHERE cpf = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement sql = conn.prepareStatement(sql_query)) {

            sql.setString(1, this.cpf);

            try (ResultSet result = sql.executeQuery()) {
                if (result.next()) {
                    return result.getInt("idCliente");
                }
                return -1;
            }
        }
    }
//    
//    public String set(int cpf) {
//        String sql_query = "select * from Cliente where cpf = ?";
//        try (Connection conn = Conexao.getConnection(); PreparedStatement sql = conn.prepareStatement(sql_query)) {
//            sql.setInt(1, cpf);
//            ResultSet result = sql.executeQuery();
//            return "Cliente adicionado com sucesso!";
//        }
//        catch (Exception e){
//            return "Falha ao adicionar cliente: " + e;
//        }
//    }
}
    