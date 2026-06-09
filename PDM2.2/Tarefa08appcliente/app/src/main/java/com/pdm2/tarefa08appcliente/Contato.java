package com.pdm2.tarefa08appcliente;

import androidx.annotation.NonNull;

public class Contato {
    private long _id;
    private String nome;
    private String telefone;

    public Contato(long _id, String nome, String telefone) {
        this._id = _id;
        this.nome = nome;
        this.telefone = telefone;
    }

    public Contato() {
    }

    public long get_id() {
        return _id;
    }

    public void set_id(long _id) {
        this._id = _id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    @NonNull
    @Override
    public String toString() {
        return nome + " - " + telefone;
    }
}
