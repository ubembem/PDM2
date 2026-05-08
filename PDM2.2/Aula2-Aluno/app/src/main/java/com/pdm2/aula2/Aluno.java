package com.pdm2.aula2;

import android.os.Parcelable;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Aluno {

    @SerializedName("id")
    @Expose
    private Integer id;
    @SerializedName("nome")
    @Expose
    private String nome;
    @SerializedName("idade")
    @Expose
    private Integer idade;
    @SerializedName("notas")
    @Expose
    private Double[] notas = new Double[3];
    @SerializedName("frequencia")
    @Expose
    private int[] frequencia = new int[10];

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getIdade() {
        return idade;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }

    public int[] getFrequencia() {
        return frequencia;
    }

    public void setFrequencia(int[] frequencia) {
        this.frequencia = frequencia;
    }

    public Double[] getNotas() {
        return notas;
    }

    public void setNotas(Double[] notas) {
        this.notas = notas;
    }

    //para calcular a media das notas do aluno que será enviado para o método passou
    public double media(){
        double media = 0;
        for (double nota : notas){
            media += nota;
        }
        if(media > 0){
            return media / notas.length;
        }
        return 0;
    }

    //Calculo da frequencia
    public double porcetagemDeFrequencia(){
        int presencas = 0;
        for (int f : frequencia){
            presencas += f;
        }
        if(presencas > 0){
            return (presencas * 100.0) / frequencia.length;
        }
        return 0;
    }

    public boolean passou(){
        return media() > 60 && porcetagemDeFrequencia() > 75;
    }

    @Override
    public String toString() {
        return  " id = " + id +
                "\n nome = " + nome +
                "\n idade = " + idade +
                "\n notas = " + Arrays.toString(notas) +
                "\n frequencia = " + Arrays.toString(frequencia) + " ,   " + porcetagemDeFrequencia() + "%";
    }
}