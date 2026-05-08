package com.prova2.ulissesdasilvabembem.model;

import java.util.List;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Dados {

    @SerializedName("info")
    @Expose
    private Info info;
    @SerializedName("data")
    @Expose
    private List<Personagem> personagem;

    /**
     * No args constructor for use in serialization
     *
     */
    public Dados() {
    }

    public Dados(Info info, List<Personagem> personagem) {
        super();
        this.info = info;
        this.personagem = personagem;
    }

    public Info getInfo() {
        return info;
    }

    public void setInfo(Info info) {
        this.info = info;
    }

    public List<Personagem> getPersonagem() {
        return personagem;
    }

    public void setPersonagem(List<Personagem> personagem) {
        this.personagem = personagem;
    }

}
