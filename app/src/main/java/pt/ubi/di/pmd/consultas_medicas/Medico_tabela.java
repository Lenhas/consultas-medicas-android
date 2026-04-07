package pt.ubi.di.pmd.consultas_medicas;

public class Medico_tabela {
    String username_medico;
    String nome_medico;
    String especialidade;
    String password_medico;

    //contrutores
    public Medico_tabela() {

    }

    public Medico_tabela(String username_medico, String nome_medico, String especialidade, String password_medico) {
        this.username_medico = username_medico;
        this.nome_medico = nome_medico;
        this.especialidade = especialidade;
        this.password_medico = password_medico;
    }
    //Setters and getters


    public String getPassword_medico() {
        return password_medico;
    }

    public void setPassword_medico(String password_medico) {
        this.password_medico = password_medico;
    }

    public String getUsername_medico() {
        return username_medico;
    }

    public void setUsername_medico(String username_medico) {
        this.username_medico = username_medico;
    }

    public String getNome_medico() {
        return nome_medico;
    }

    public void setNome_medico(String nome_medico) {
        this.nome_medico = nome_medico;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }
}
