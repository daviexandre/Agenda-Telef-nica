package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import model.Contato;
import model.Telefone;

public class ContatoDAO {

    // Cadastrar novo contato
    public boolean cadastrar(Contato contato, int usuarioId) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "INSERT INTO contatos (usuario_id, nome, sobrenome, data_nascimento, parentesco) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
            ps.setInt(1, usuarioId);
            ps.setString(2, contato.getNome());
            ps.setString(3, contato.getSobrenome());
            ps.setString(4, contato.getDataNascimento());
            ps.setString(5, contato.getParentesco());
            int affectedRows = ps.executeUpdate();

            if (affectedRows == 0) return false;

            // Pegar o ID gerado do contato
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                int contatoId = rs.getInt(1);
                for (Telefone tel : contato.getTelefones()) {
                    sql = "INSERT INTO telefones (contato_id, numero) VALUES (?, ?)";
                    ps = conn.prepareStatement(sql);
                    ps.setInt(1, contatoId);
                    ps.setString(2, tel.getNumero());
                    ps.executeUpdate();
                }
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Listar todos os contatos de um usuário
    public ArrayList<Contato> listar(int usuarioId) {
        ArrayList<Contato> contatos = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM contatos WHERE usuario_id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, usuarioId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Contato c = new Contato();
                c.setId(rs.getInt("id"));
                c.setNome(rs.getString("nome"));
                c.setSobrenome(rs.getString("sobrenome"));
                c.setDataNascimento(rs.getString("data_nascimento"));
                c.setParentesco(rs.getString("parentesco"));

                // Buscar telefones
                String sqlTel = "SELECT * FROM telefones WHERE contato_id = ?";
                PreparedStatement psTel = conn.prepareStatement(sqlTel);
                psTel.setInt(1, c.getId());
                ResultSet rsTel = psTel.executeQuery();
                ArrayList<Telefone> telefones = new ArrayList<>();
                while (rsTel.next()) {
                    Telefone tel = new Telefone();
                    tel.setId(rsTel.getInt("id"));
                    tel.setNumero(rsTel.getString("numero"));
                    telefones.add(tel);
                }
                c.setTelefones(telefones);

                contatos.add(c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return contatos;
    }

    // Buscar contato pelo ID
    public Contato buscarPorId(int id) {
        Contato contato = null;
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM contatos WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                contato = new Contato();
                contato.setId(rs.getInt("id"));
                contato.setNome(rs.getString("nome"));
                contato.setSobrenome(rs.getString("sobrenome"));
                contato.setDataNascimento(rs.getString("data_nascimento"));
                contato.setParentesco(rs.getString("parentesco"));

                // Buscar telefones
                sql = "SELECT * FROM telefones WHERE contato_id = ?";
                ps = conn.prepareStatement(sql);
                ps.setInt(1, id);
                ResultSet rsTel = ps.executeQuery();
                ArrayList<Telefone> telefones = new ArrayList<>();
                while (rsTel.next()) {
                    Telefone tel = new Telefone();
                    tel.setId(rsTel.getInt("id"));
                    tel.setNumero(rsTel.getString("numero"));
                    telefones.add(tel);
                }
                contato.setTelefones(telefones);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return contato;
    }

    // Atualizar contato
    public boolean atualizar(Contato contato) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "UPDATE contatos SET nome=?, sobrenome=?, data_nascimento=?, parentesco=? WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, contato.getNome());
            ps.setString(2, contato.getSobrenome());
            ps.setString(3, contato.getDataNascimento());
            ps.setString(4, contato.getParentesco());
            ps.setInt(5, contato.getId());
            ps.executeUpdate();

            // Deletar telefones antigos
            sql = "DELETE FROM telefones WHERE contato_id=?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, contato.getId());
            ps.executeUpdate();

            // Inserir novos telefones
            for (Telefone tel : contato.getTelefones()) {
                sql = "INSERT INTO telefones (contato_id, numero) VALUES (?, ?)";
                ps = conn.prepareStatement(sql);
                ps.setInt(1, contato.getId());
                ps.setString(2, tel.getNumero());
                ps.executeUpdate();
            }

            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Excluir contato
    public boolean excluir(int id) {
        try (Connection conn = DBConnection.getConnection()) {
            // Deletar telefones
            String sql = "DELETE FROM telefones WHERE contato_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();

            // Deletar contato
            sql = "DELETE FROM contatos WHERE id=?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();

            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
