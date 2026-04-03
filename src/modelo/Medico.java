package modelo;

public class Medico {
    private int id;
    private String nome;
    private String crm;
    private String especialidade;
    private String horarioAtendimento;

    public Medico() {}

    public Medico(int id, String nome, String crm, String especialidade, String horarioAtendimento) {
        this.id = id;
        this.nome = nome;
        this.crm = crm;
        this.especialidade = especialidade;
        this.horarioAtendimento = horarioAtendimento;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getCrm() { return crm; }
    public void setCrm(String crm) { this.crm = crm; }
    public String getEspecialidade() { return especialidade; }
    public void setEspecialidade(String especialidade) { this.especialidade = especialidade; }
    public String getHorarioAtendimento() { return horarioAtendimento; }
    public void setHorarioAtendimento(String horarioAtendimento) { this.horarioAtendimento = horarioAtendimento; }
}