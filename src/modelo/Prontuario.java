package modelo;

public class Prontuario {
    private int id;
    private Consulta consulta;
    private String observacoes;
    private String receita;

    public Prontuario() {}

    public Prontuario(int id, Consulta consulta, String observacoes, String receita) {
        this.id = id;
        this.consulta = consulta;
        this.observacoes = observacoes;
        this.receita = receita;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public Consulta getConsulta() { return consulta; }
    public void setConsulta(Consulta consulta) { this.consulta = consulta; }
    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }
    public String getReceita() { return receita; }
    public void setReceita(String receita) { this.receita = receita; }
}