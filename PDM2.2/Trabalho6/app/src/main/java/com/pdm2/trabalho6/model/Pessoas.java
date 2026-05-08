package com.pdm2.trabalho6.model;

import java.util.List;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Pessoas {

    @SerializedName("pessoas")
    @Expose
    private List<Pessoa> pessoas;

    /**
     * No args constructor for use in serialization
     *
     */
    public Pessoas() {
    }

    public Pessoas(List<Pessoa> pessoas) {
        super();
        this.pessoas = pessoas;
    }

    public List<Pessoa> getPessoas() {
        return pessoas;
    }

    public void setPessoas(List<Pessoa> pessoas) {
        this.pessoas = pessoas;
    }

}