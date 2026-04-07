package pt.ubi.di.pmd.consultas_medicas;

public class Compromisso_tabela {
    int dia;
    int mes;
    int ano;
    int horas;
    String username_medico_estrangeiro;
    String username_paciente_estrangeiro;

    //construtores
    Compromisso_tabela() {

    }

    public Compromisso_tabela(int dia, int mes, int ano, int horas, String username_medico_estrangeiro, String username_paciente_estrangeiro) {
        this.dia = dia;
        this.mes = mes;
        this.ano = ano;
        this.horas = horas;
        this.username_medico_estrangeiro = username_medico_estrangeiro;
        this.username_paciente_estrangeiro = username_paciente_estrangeiro;
    }

    //Setters and getters

    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public int getHoras() {
        return horas;
    }

    public void setHoras(int horas) {
        this.horas = horas;
    }

    public String getUsername_medico_estrangeiro() {
        return username_medico_estrangeiro;
    }

    public void setUsername_medico_estrangeiro(String username_medico_estrangeiro) {
        this.username_medico_estrangeiro = username_medico_estrangeiro;
    }

    public String getUsername_paciente_estrangeiro() {
        return username_paciente_estrangeiro;
    }

    public void setUsername_paciente_estrangeiro(String username_paciente_estrangeiro) {
        this.username_paciente_estrangeiro = username_paciente_estrangeiro;
    }
}


