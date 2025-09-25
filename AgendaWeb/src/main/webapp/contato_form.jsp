<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="dao.ContatoDAO" %>
<%@ page import="model.Contato" %>
<%@ page import="model.Usuario" %>
<%
    Usuario usuario = (Usuario) session.getAttribute("usuario");
    if(usuario == null){
        response.sendRedirect("index.jsp");
        return;
    }

    Contato contato = null;
    String idParam = request.getParameter("id");
    if(idParam != null){
        int id = Integer.parseInt(idParam);
        ContatoDAO dao = new ContatoDAO();
        contato = dao.buscarPorId(id);
    }
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title><%= contato != null ? "Editar Contato" : "Novo Contato" %></title>
<link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">
    <h1><%= contato != null ? "Editar Contato" : "Novo Contato" %></h1>
    <form action="contato" method="post">
        <input type="hidden" name="acao" value="<%= contato != null ? "atualizar" : "cadastrar" %>">
        <% if(contato != null){ %>
            <input type="hidden" name="id" value="<%= contato.getId() %>">
        <% } %>
        <label>Nome:</label>
        <input type="text" name="nome" value="<%= contato != null ? contato.getNome() : "" %>" required><br>
        <label>Sobrenome:</label>
        <input type="text" name="sobrenome" value="<%= contato != null ? contato.getSobrenome() : "" %>" required><br>
        <label>Data Nascimento:</label>
        <input type="date" name="data_nascimento" value="<%= contato != null ? contato.getDataNascimento() : "" %>" required><br>
        <label>Parentesco:</label>
        <input type="text" name="parentesco" value="<%= contato != null ? contato.getParentesco() : "" %>"><br>
        <label>Telefones (separar por vírgula):</label>
        <input type="text" name="telefones" value="<%= contato != null ? contato.getTelefonesAsString() : "" %>" required><br>
        <button type="submit"><%= contato != null ? "Atualizar" : "Cadastrar" %></button>
    </form>
    <p><a href="contatos.jsp">Voltar à lista de contatos</a></p>
</div>
</body>
</html>
