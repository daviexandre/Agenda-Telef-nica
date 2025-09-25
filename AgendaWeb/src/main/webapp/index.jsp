<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login - AgendaWeb</title>
<link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="container">
        <h1>Login</h1>
        <form action="login" method="post">
            <label>E-mail:</label>
            <input type="email" name="email" required><br>
            <label>Senha:</label>
            <input type="password" name="senha" required><br>
            <button type="submit">Entrar</button>
        </form>
        <p><a href="cadastro.jsp">Cadastrar novo usuário</a></p>
        <p class="erro">${erro}</p>
        <p class="mensagem">${mensagem}</p>
    </div>
</body>
</html>
