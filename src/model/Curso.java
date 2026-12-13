package model;

public class Curso {

    private int cod_C;
    private String nome;
    private String turno;

    public Curso() {

    }
    public Curso(int cod_C, String nome, String turno) {
        this.cod_C = cod_C;
        this.nome = nome;
        this.turno = turno;
    }

    public int getCod_C() {
        return cod_C;
    }

    public void setCod_C(int cod_C) {
        this.cod_C = cod_C;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }
}
