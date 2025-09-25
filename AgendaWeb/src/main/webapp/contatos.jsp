<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="model.Contato" %>
<%@ page import="dao.ContatoDAO" %>
<%@ page import="model.Usuario" %>
<%
    Usuario usuario = (Usuario) session.getAttribute("usuario");
    if(usuario == null){
        response.sendRedirect("index.jsp");
        return;
    }
    ContatoDAO dao = new ContatoDAO();
    List<Contato> contatos = dao.listar(usuario.getId());
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Meus Contatos - AgendaWeb</title>
<link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="container">
        <h1>Meus Contatos</h1>
        <p><a href="contato_form.jsp">Adicionar Novo Contato</a> | <a href="logout">Sair</a></p>
        <p class="mensagem">${mensagem}</p>
        <table>
            <tr>
                <th>Nome</th>
                <th>Sobrenome</th>
                <th>Data Nascimento</th>
                <th>Parentesco</th>
                <th>Telefones</th>
                <th>Ações</th>
            </tr>
            <%
                for(Contato c : contatos){
            %>
            <tr>
                <td><%= c.getNome() %></td>
                <td><%= c.getSobrenome() %></td>
                <td><%= c.getDataNascimento() %></td>
                <td><%= c.getParentesco() %></td>
                <td>
                    <%
                        for(int i=0;i<c.getTelefones().size();i++){
                            out.print(c.getTelefones().get(i).getNumero());
                            if(i < c.getTelefones().size()-1) out.print(", ");
                        }
                    %>
                </td>
                <td>
                    <form action="contato" method="post" style="display:inline;">
                        <input type="hidden" name="acao" value="excluir">
                        <input type="hidden" name="id" value="<%=c.getId()%>">
                        <button type="submit">Excluir</button>
                    </form>
                    <form action="contato_form.jsp" method="get" style="display:inline;">
                        <input type="hidden" name="id" value="<%=c.getId()%>">
                        <button type="submit">Editar</button>
                    </form>
                </td>
            </tr>
            <%
                }
            %>
        </table>
    </div>
</body>
</html>
