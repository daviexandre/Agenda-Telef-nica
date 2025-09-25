<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Cadastro - AgendaWeb</title>
<link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="container">
        <h1>Cadastro de Usuário</h1>
        <form action="cadastrar" method="post">
            <label>Nome:</label>
            <input type="text" name="nome" required><br>
            <label>E-mail:</label>
            <input type="email" name="email" required><br>
            <label>Senha:</label>
            <input type="password" name="senha" required><br>
            <button type="submit">Cadastrar</button>
        </form>
        <p><a href="index.jsp">Voltar ao login</a></p>
        <p class="erro">${erro}</p>
        <p class="mensagem">${mensagem}</p>
    </div>
</body>
</html>
