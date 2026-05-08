package com.pdm2.navdrawer10022026.model;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.pdm2.navdrawer10022026.R;
import java.util.List;

public class Student {

    @SerializedName("nome")
    @Expose
    private String nome;

    @SerializedName("idade")
    @Expose
    private Integer idade;

    @SerializedName("notas")
    @Expose
    private List<Float> notas;

    @SerializedName("presenca")
    @Expose
    private List<Boolean> presenca;

    public Student() {
    }

    public Student(String nome, Integer idade, List<Float> notas, List<Boolean> presenca) {
        this.nome = nome;
        this.idade = idade;
        this.notas = notas;
        this.presenca = presenca;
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

    public List<Float> getNotas() {
        return notas;
    }

    public void setNotas(List<Float> notas) {
        this.notas = notas;
    }

    public List<Boolean> getPresenca() {
        return presenca;
    }

    public void setPresenca(List<Boolean> presenca) {
        this.presenca = presenca;
    }

    public float getCalcularMedia() {
        if (notas == null || notas.isEmpty()) return 0f;

        float soma = 0f;
        for (Float nota : notas) {
            soma += nota;
        }
        return soma / notas.size();
    }

    public float getCalcularPresenca() {
        if (presenca == null || presenca.isEmpty()) return 0f;

        int quantidadePresenca = 0;
        for (Boolean p : presenca) {
            if (p) quantidadePresenca++;
        }

        Log.i("Presenca", "Tamanho: " + presenca.size() + " | Presenças: " + quantidadePresenca);
        return (float) quantidadePresenca / presenca.size();
    }

    public boolean getAprovado() {
        float media = getCalcularMedia();
        float presenca = getCalcularPresenca();
        return media >= 6.0f && presenca >= 0.75f;
    }

    public String getStatusAprovacao() {
        if(getAprovado()){
            return "Aprovado";
        }else{
            return "Reprovado";
        }
    }

    public int getCorStatus() {
        if(getAprovado()){
            return R.color.vermelho;
        }else{
            return R.color.azul;
        }
    }

    @NonNull
    @Override
    public String toString() {
        return "Student{" +
                "nome='" + nome + '\'' +
                ", idade=" + idade +
                ", notas=" + notas +
                ", presenca=" + presenca +
                '}';
    }
}