package com.pdm2.trabalho3.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

import java.util.ArrayList;
import java.util.List;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.pdm2.trabalho3.R;

public class Student implements Parcelable {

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

    /**
     * No args constructor for use in serialization
     *
     */
    public Student() {
    }

    public Student(String nome, Integer idade, List<Float> notas, List<Boolean> presenca) {
        super();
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
            return R.color.verdeclaro;
        }else{
            return R.color.vermelho;
        }
    }

    public void setPresenca(List<Boolean> presenca) {
        this.presenca = presenca;
    }

    protected Student(Parcel in) {
        nome = in.readString();

        byte idadeFlag = in.readByte();
        idade = (idadeFlag == 0) ? null : in.readInt();

        byte notasFlag = in.readByte();
        if (notasFlag == 1) {
            int size = in.readInt();
            notas = new ArrayList<>(size);
            for (int i = 0; i < size; i++) {
                notas.add(in.readFloat());
            }
        } else {
            notas = null;
        }

        byte presencaFlag = in.readByte();
        if (presencaFlag == 1) {
            int size = in.readInt();
            presenca = new ArrayList<>(size);
            for (int i = 0; i < size; i++) {
                presenca.add(in.readByte() != 0);
            }
        } else {
            presenca = null;
        }
    }

    public static final Creator<Student> CREATOR = new Creator<Student>() {
        @Override
        public Student createFromParcel(Parcel in) {
            return new Student(in);
        }

        @Override
        public Student[] newArray(int size) {
            return new Student[size];
        }
    };

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(nome);

        if (idade == null) {
            dest.writeByte((byte) 0);
        } else {
            dest.writeByte((byte) 1);
            dest.writeInt(idade);
        }

        if (notas == null) {
            dest.writeByte((byte) 0);
        } else {
            dest.writeByte((byte) 1);
            dest.writeInt(notas.size());
            for (Float nota : notas) {
                dest.writeFloat(nota);
            }
        }

        if (presenca == null) {
            dest.writeByte((byte) 0);
        } else {
            dest.writeByte((byte) 1);
            dest.writeInt(presenca.size());
            for (Boolean p : presenca) {
                dest.writeByte((byte) (p ? 1 : 0));
            }
        }
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public String toString() {
        return "Student{" +
                "idade=" + idade +
                ", nome='" + nome + '\'' +
                ", notas=" + notas +
                ", presenca=" + presenca +
                '}';
    }
}