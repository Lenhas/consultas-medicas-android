package pt.ubi.di.pmd.consultas_medicas;

public class Paciente_tabela {
    String username_paciente;
    String nome_paciente;
    String email;
    String password_paciente;

    // construtores

    public Paciente_tabela() {

    }

    public Paciente_tabela(String username_paciente, String nome_paciente, String email, String password_paciente) {
        this.username_paciente = username_paciente;
        this.nome_paciente = nome_paciente;
        this.email = email;
        this.password_paciente = password_paciente;
    }
    //Setters and Getters


    public String getPassword_paciente() {
        return password_paciente;
    }

    public void setPassword_paciente(String password_paciente) {
        this.password_paciente = password_paciente;
    }

    public String getUsername_paciente() {
        return username_paciente;
    }

    public void setUsername_paciente(String username_paciente) {
        this.username_paciente = username_paciente;
    }

    public String getNome_paciente() {
        return nome_paciente;
    }

    public void setNome_paciente(String nome_paciente) {
        this.nome_paciente = nome_paciente;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
