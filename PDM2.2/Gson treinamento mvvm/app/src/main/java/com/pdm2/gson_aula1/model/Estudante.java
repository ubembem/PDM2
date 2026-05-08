package com.pdm2.gson_aula1.model;

public class Estudante {
    private String nome;
    private String curso;
    private int idade;

    /**
     * No args constructor for use in serialization
     *
     */
    public Estudante() {
    }

    public Estudante(String nome, String curso, int idade) {
        super();
        this.nome = nome;
        this.curso = curso;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }
}