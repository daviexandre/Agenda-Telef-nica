package servlets;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.ContatoDAO;
import model.Contato;
import model.Telefone;
import model.Usuario;

@WebServlet("/contato")
public class ContatoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Usuario usuario = (Usuario) session.getAttribute("usuario");
        if (usuario == null) {
            response.sendRedirect("index.jsp");
            return;
        }

        String acao = request.getParameter("acao");
        ContatoDAO dao = new ContatoDAO();

        if ("cadastrar".equals(acao)) {
            Contato contato = new Contato();
            contato.setUsuarioId(usuario.getId());
            contato.setNome(request.getParameter("nome"));
            contato.setSobrenome(request.getParameter("sobrenome"));
            contato.setDataNascimento(request.getParameter("data_nascimento"));
            contato.setParentesco(request.getParameter("parentesco"));

            // Telefones (separados por vírgula)
            String[] numeros = request.getParameter("telefones").split(",");
            List<Telefone> listaTelefones = new ArrayList<>();
            for (String n : numeros) {
                Telefone tel = new Telefone();
                tel.setNumero(n.trim());
                listaTelefones.add(tel);
            }
            contato.setTelefones(listaTelefones);

            // ✅ Corrigido: passar também o usuarioId
            boolean sucesso = dao.cadastrar(contato, usuario.getId());
            session.setAttribute("mensagem", sucesso ? "Contato cadastrado!" : "Erro ao cadastrar contato.");
            response.sendRedirect("contatos.jsp");

        } else if ("excluir".equals(acao)) {
            int id = Integer.parseInt(request.getParameter("id"));
            boolean sucesso = dao.excluir(id);
            session.setAttribute("mensagem", sucesso ? "Contato excluído!" : "Erro ao excluir contato.");
            response.sendRedirect("contatos.jsp");

        } else if ("atualizar".equals(acao)) {
            int id = Integer.parseInt(request.getParameter("id"));
            Contato contato = new Contato();
            contato.setId(id);
            contato.setUsuarioId(usuario.getId());
            contato.setNome(request.getParameter("nome"));
            contato.setSobrenome(request.getParameter("sobrenome"));
            contato.setDataNascimento(request.getParameter("data_nascimento"));
            contato.setParentesco(request.getParameter("parentesco"));

            String[] numeros = request.getParameter("telefones").split(",");
            List<Telefone> listaTelefones = new ArrayList<>();
            for (String n : numeros) {
                Telefone tel = new Telefone();
                tel.setNumero(n.trim());
                listaTelefones.add(tel);
            }
            contato.setTelefones(listaTelefones);

            boolean sucesso = dao.atualizar(contato);
            session.setAttribute("mensagem", sucesso ? "Contato atualizado!" : "Erro ao atualizar contato.");
            response.sendRedirect("contatos.jsp");
        }
    }
}
