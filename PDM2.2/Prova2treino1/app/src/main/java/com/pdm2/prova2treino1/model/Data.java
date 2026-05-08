package com.pdm2.prova2treino1.model;

import java.util.List;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Data {

    @SerializedName("info")
    @Expose
    private Info info;
    @SerializedName("data")
    @Expose
    private List<Personagem> personagens;

    /**
     * No args constructor for use in serialization
     *
     */
    public Data() {
    }

    public Data(Info info, List<Personagem> data) {
        super();
        this.info = info;
        this.personagens = data;
    }

    public Info getInfo() {
        return info;
    }

    public void setInfo(Info info) {
        this.info = info;
    }

    public List<Personagem> getData() {
        return personagens;
    }

    public void setData(List<Personagem> data) {
        this.personagens = data;
    }

}
