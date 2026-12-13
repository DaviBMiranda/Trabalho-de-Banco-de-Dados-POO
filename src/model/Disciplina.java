package model;

public class Disciplina {

    private int cod_D;
    private String nome;
    private int cargaHoraria;

    public Disciplina() {

    }
    public Disciplina(int cod_D, String nome, int cargaHoraria) {
        this.cod_D = cod_D;
        this.nome = nome;
        this.cargaHoraria = cargaHoraria;
    }

    public int getCod_D() {
        return cod_D;
    }

    public void setCod_D(int cod_D) {
        this.cod_D = cod_D;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(int cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }
}
