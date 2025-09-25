package model;

public class Telefone {
    private int id;
    private int contatoId;
    private String numero;

    public Telefone() {}

    // getters e setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getContatoId() { return contatoId; }
    public void setContatoId(int contatoId) { this.contatoId = contatoId; }
    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }
}
