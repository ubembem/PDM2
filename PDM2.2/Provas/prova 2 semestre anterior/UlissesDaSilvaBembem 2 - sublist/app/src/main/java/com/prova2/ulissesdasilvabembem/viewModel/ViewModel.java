package com.prova2.ulissesdasilvabembem.viewModel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.prova2.ulissesdasilvabembem.model.Personagem;
import java.util.ArrayList;
import java.util.List;

public class ViewModel extends androidx.lifecycle.ViewModel {
    private final MutableLiveData<List<Personagem>> sublistaDePersonagens = new MutableLiveData<>();

    public LiveData<List<Personagem>> getSublistaDePersonagens() {
        return sublistaDePersonagens;
    }

    public void prepararSublista(List<Personagem> listaCompleta, int quantidade) {
        if (listaCompleta != null) {
            List<Personagem> filtrados = new ArrayList<>(listaCompleta.subList(0, quantidade));
            sublistaDePersonagens.setValue(filtrados);
        }
    }
}