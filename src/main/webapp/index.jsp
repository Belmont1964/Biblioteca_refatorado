<%-- 
    Document   : index
    Created on : Nov 28, 2025, 9:15:41 AM
    Author     : vinic
--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Biblioteca UFF</title>
        <link rel="stylesheet" href="index.css">
    </head>
    <body>

        <header class="header">
            <h2>Biblioteca UFF</h2>
        </header>
        <div class="corpo">
            <h1>Bem vindo à Biblioteca da UFF</h1>
            <h3>Aqui você consulta livros e realiza empréstimos de forma prática.</h3>
        </div>
        
        <c:if test="${not empty resultado}">
            <div class="msg">${resultado}</div>
        </c:if>

        <c:if test="${not empty msg}">
            <div class="msg">${msg}</div>
        </c:if>

        <div class="card">
            <h2>Buscar Livro</h2>
            <form action="BuscarLivro" method="get">
                <label>Título:</label>
                <input type="text" name="book">

                <label>Autor:</label>
                <input type="text" name="author">

                <button type="submit">Buscar</button>
                        </form>
                <c:if test="${not empty livros}">
                    <h3>Resultado da Busca:</h3>

                    <div class="lista-livros">
                        <c:forEach var="livro" items="${livros}">
                            <div class="livro-item">
                                <p><strong>ID:</strong> ${livro.idLivro}</p>
                                <p><strong>Título:</strong> ${livro.titulo}</p>
                                <p><strong>Autor:</strong> ${livro.autor}</p>
                                <p><strong>Edição:</strong> ${livro.edicao}</p>
                                <p><strong>Local:</strong> ${livro.lugar}</p>
                                <p><strong>Status:</strong> ${livro.statusLivro}</p>
                                <form action="EmprestarLivro" method="post">
                                    <h3> Emprestar livro para cliente </h3><br>
                                    <label>CPF:</label><input type="text" name="cpf">            
                                    <button type="submit">Emprestar</button>
                                    <input type="hidden" name="idLivro" value="${livro.idLivro}">
                                </form>
                                <hr>
                            </div>
                        </c:forEach>
                    </div>
                </c:if>

                <c:if test="${empty livros && not empty resultado}">
                    <p>Nenhum livro encontrado.</p>
                </c:if>
        </div>

        <div class="card">
            <h2>Cadastrar Cliente</h2>
            <form action="CadastrarCliente" method="post">
                <label>Nome:</label>
                <input type="text" name="nome">

                <label>CPF:</label>
                <input type="text" name="cpf">

                <label>DDD:</label>
                <input type="text" name="ddd">

                <label>Telefone:</label>
                <input type="text" name="tel">

                <label>Email:</label>
                <input type="text" name="email">

                <label>Senha:</label>
                <input type="password" name="senha">

                <label>Confirmar Senha:</label>
                <input type="password" name="confirmaSenha">

                <button type="submit">Cadastrar</button>
            </form>
        </div>

        <div class="card">
            <h2>Cadastrar Livro</h2>
            <form action="CadastrarLivro" method="post">
                <label>Título:</label>
                <input type="text" name="titulo">

                <label>Autor:</label>
                <input type="text" name="autor">

                <label>Edição:</label>
                <input type="text" name="edicao">

                <label>Corredor (c):</label>
                <input type="text" name="c">

                <label>Prateleira (p):</label>
                <input type="text" name="p">

                <label>Espaço (e):</label>
                <input type="text" name="e">

                <button type="submit">Cadastrar</button>
            </form>
        </div>
            
        <div class="card">
            <h2>Consultar Histórico</h2>
            <form action="getHistorico" method="get">
                <label>CPF:</label>
                <input type="text" name="cpf">
                <button type="submit">Consultar</button>
            </form>
            <c:if test="${not empty emprestimos}">
                <h3>Histórico de Empréstimos:</h3>

                <div class="lista-emprestimos">
                    <c:forEach var="emprestimo" items="${emprestimos}">
                        <div class="livro-item">

                            <p><strong>Título:</strong> ${emprestimo.titulo}</p>
                            <p><strong>Autor:</strong> ${emprestimo.autor}</p>
                            <p><strong>Data do Empréstimo:</strong> ${emprestimo.dataEmp}</p>

                            <c:if test="${emprestimo.dataDev ne null}">
                                <p><strong>Data da Devolução:</strong> ${emprestimo.dataDev}</p>
                            </c:if>

                            <c:if test="${emprestimo.multa gt 0}">
                                <p><strong>Multa:</strong> R$ ${emprestimo.multa}</p>
                            </c:if>
                            <c:if test="${emprestimo.dataDev == null}">
                                <form action="DevolucaoLivro" method="post">
                                    <h3> Devolver livro: </h3><br>
                                    <button type="submit">Devolver livro</button>
                                    <input type="hidden" name="idLivro" value="${emprestimo.idLivro}">
                                    <input type="hidden" name="idCliente" value="${emprestimo.idCliente}">
                                    <input type="hidden" name="dataEmp" value="${emprestimo.dataEmp}"> 
                                </form>
                            </c:if>   
                            <hr>
                        </div>
                    </c:forEach>
                </div>
            </c:if>

            <c:if test="${empty emprestimos && not empty resultado}">
                <p>Nenhum empréstimo encontrado para este CPF.</p>
            </c:if>
        </div>

        <footer class="footer">
            <p>Biblioteca UFF - Universidade Federal Fluminense | Niterói, RJ</p>
            <p>Desenvolvimento Acadêmico | Contato: bibliotecauff@gmail.com.br</p>
        </footer>

    </body>
</html>
