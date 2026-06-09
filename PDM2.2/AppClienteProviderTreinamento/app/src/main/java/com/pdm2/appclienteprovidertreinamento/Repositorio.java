package com.pdm2.appclienteprovidertreinamento;

import android.app.Application;

import androidx.lifecycle.MutableLiveData;

import java.util.List;

public class Repositorio {

    public Repositorio(Application application) {
    }

    public void excluirContato(Contato contato) {
    }

    public void atualizarContato(Contato contato) {
    }

    public Contato buscarContatoPorId(long id) {
        return null;
    }

    public void adicionarContato(Contato contato) {
    }

    public MutableLiveData<List<Contato>> listarContatos() {
        MutableLiveData<List<Contato>> contatos = new MutableLiveData<>();
        return contatos;
    }
}
