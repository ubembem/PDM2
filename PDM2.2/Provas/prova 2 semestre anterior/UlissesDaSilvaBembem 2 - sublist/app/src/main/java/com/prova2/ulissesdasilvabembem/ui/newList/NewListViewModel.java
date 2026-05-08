package com.prova2.ulissesdasilvabembem.ui.newList;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class NewListViewModel extends ViewModel {
    private final MutableLiveData<String> erroValidacao = new MutableLiveData<>();

    public LiveData<String> getErroValidacao() {
        return erroValidacao;
    }

    public boolean validarQuantidade(int qtd, int maximo) {
        if (qtd <= 0) {
            erroValidacao.setValue("Selecione uma quantidade maior que 0");
            return false;
        }
        return true;
    }
}