package com.pdm2.trabalho6.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.Calendar;

public class Pessoa {

    @SerializedName("nome")
    @Expose
    private String nome;
    @SerializedName("anoNascimento")
    @Expose
    private Integer anoNascimento;
    @SerializedName("altura")
    @Expose
    private Float altura;
    @SerializedName("massa")
    @Expose
    private Float massa;

    /**
     * No args constructor for use in serialization
     *
     */
    public Pessoa() {
    }

    public Pessoa(String nome, Integer anoNascimento, Float altura, Float massa) {
        super();
        this.nome = nome;
        this.anoNascimento = anoNascimento;
        this.altura = altura;
        this.massa = massa;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getAnoNascimento() {
        return anoNascimento;
    }

    public void setAnoNascimento(Integer anoNascimento) {
        this.anoNascimento = anoNascimento;
    }

    public Float getAltura() {
        return altura;
    }

    public void setAltura(Float altura) {
        this.altura = altura;
    }

    public Float getMassa() {
        return massa;
    }

    public void setMassa(Float massa) {
        this.massa = massa;
    }

    public int getIdade(){
        int idade = Calendar.getInstance().get(Calendar.YEAR) - getAnoNascimento();
        return idade;
    }

    public String getIdadeString(){
        String idade = String.valueOf(Calendar.getInstance().get(Calendar.YEAR) - getAnoNascimento());
        return idade;
    }
}