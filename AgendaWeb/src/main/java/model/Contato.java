package model;

import java.util.List;

public class Contato {
    private int id;
    private int usuarioId;
    private String nome;
    private String sobrenome;
    private String dataNascimento;
    private String parentesco;
    private List<Telefone> telefones; // 1 ou mais telefones

    public Contato() {}

    // getters e setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getUsuarioId() { return usuarioId; }
    public void setUsuarioId(int usuarioId) { this.usuarioId = usuarioId; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getSobrenome() { return sobrenome; }
    public void setSobrenome(String sobrenome) { this.sobrenome = sobrenome; }
    public String getDataNascimento() { return dataNascimento; }
    public void setDataNascimento(String dataNascimento) { this.dataNascimento = dataNascimento; }
    public String getParentesco() { return parentesco; }
    public void setParentesco(String parentesco) { this.parentesco = parentesco; }
    public List<Telefone> getTelefones() { return telefones; }
    public void setTelefones(List<Telefone> telefones) { this.telefones = telefones; }

    // ==============================
    // Método adicional que retorna os telefones como string separada por vírgula
    // ==============================
    public String getTelefonesAsString() {
        if (telefones == null || telefones.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < telefones.size(); i++) {
            sb.append(telefones.get(i).getNumero());
            if (i < telefones.size() - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }
}
