package com.pdm2.trabalho14parte1.data.local.entity;

import androidx.annotation.NonNull;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Pessoa {

    @SerializedName("nome")
    @Expose
    private String nome;
    @SerializedName("ano_nascimento")
    @Expose
    private Integer anoNascimento;
    @SerializedName("altura")
    @Expose
    private Float altura;
    @SerializedName("peso")
    @Expose
    private Float peso;

    /**
     * No args constructor for use in serialization
     *
     */
    public Pessoa() {
    }

    public Pessoa(String nome, Integer anoNascimento, Float altura, Float peso) {
        super();
        this.nome = nome;
        this.anoNascimento = anoNascimento;
        this.altura = altura;
        this.peso = peso;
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

    public Float getPeso() {
        return peso;
    }

    public void setPeso(Float peso) {
        this.peso = peso;
    }

    @NonNull
    @Override
    public String toString() {
        return "Pessoa{" +
                "altura=" + altura +
                ", nome='" + nome + '\'' +
                ", anoNascimento=" + anoNascimento +
                ", peso=" + peso +
                '}';
    }
}
