package com.prova2.ulissesdasilvabembem.ui.home;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.prova2.ulissesdasilvabembem.banco.PersonagemBanco;
import com.prova2.ulissesdasilvabembem.model.Personagem;

import java.util.List;

public class HomeViewModel extends AndroidViewModel {
    private final MutableLiveData<List<Personagem>> personagens = new MutableLiveData<>();
    private PersonagemBanco personagemBanco;


    public HomeViewModel(@NonNull Application application) {
        super(application);
        personagemBanco = new PersonagemBanco(application);
        carregarDadosDoBanco();
    }

    public LiveData<List<Personagem>> getPersonagens() {
        return personagens;
    }

    public void carregarDadosDoBanco() {
        List<Personagem> lista = personagemBanco.buscarTodosDoBanco();
        personagens.setValue(lista);
    }
}