package com.pdm2.tarefa08appcliente;

import android.app.Application;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.List;

public class MainViewModel extends AndroidViewModel {
    private final MutableLiveData<List<Contato>> listaDeContatos = new MutableLiveData<>();
    private final Repositorio repositorio;

    public MainViewModel(Application application) {
        super(application);
        repositorio = new Repositorio(application);
        //fiquei na dúvida se a senhora disse pra criar um botao para carregar os contatos,
        // esse método era para carregar autormaticamente ao criar a view, daí vou deixar comentado
        //e só vai exibir ao clicar no botão -> exibir contatos

        //atualizarLista();
    }

    public LiveData<List<Contato>> getListaDeContatos() {
        return listaDeContatos;
    }

    public Contato getContato(int indice) {
        Contato contato = null;
        if (listaDeContatos.getValue() != null && indice <= listaDeContatos.getValue().size()) {
            contato = listaDeContatos.getValue().get(indice);
        }
        return contato;
    }

    public void adicionarContato(Contato contato) {
        repositorio.adicionarContato(contato);
        atualizarLista();
    }

    public void removerContato(Contato contato) {
        repositorio.removerContato(contato);
        atualizarLista();
    }

    public void atualizarContato(Contato contato) {
        repositorio.atualizarContato(contato);
        atualizarLista();
    }

    public void atualizarLista(){
        listaDeContatos.setValue(repositorio.getListaDeContatos());
    }
}
