package com.pdm2.prova2treino1;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.pdm2.prova2treino1.dados.Repositorio;
import com.pdm2.prova2treino1.model.Personagem;

import java.util.List;

public class SharedViewModel extends ViewModel {
    private Repositorio repositorio;
    private MutableLiveData<List<Personagem>> lista = new MutableLiveData<>();
    private MutableLiveData<List<Personagem>> sublista = new MutableLiveData<>();
    private MutableLiveData<String> mensagem;
    public SharedViewModel() {
        this.repositorio = new Repositorio();
        mensagem = new MutableLiveData<>();
    }
    public LiveData<List<Personagem>> getLista() {
        return lista;
    }
    public LiveData<String> getMensagem() {
        return mensagem;
    }
    public void carregarDados() {
        if (lista.getValue() != null && !lista.getValue().isEmpty()) {
            return;
        }
        repositorio.obterDados(new Repositorio.Callback() {
            @Override
            public void sucesso(List<Personagem> itens) {
                lista.postValue(itens);
            }
            @Override
            public void erro(String msg) {
                mensagem.postValue(msg);
            }
        });
    }
    @Override
    protected void onCleared() {
        super.onCleared();
        repositorio.shutdown();
    }

    public LiveData<List<Personagem>> getSublista() {
        return sublista;
    }

    public void gerarSubLista(int quantidade, List<Personagem> lista) {
        if(lista != null && !lista.isEmpty()){
            sublista.postValue(lista.subList(0, quantidade));
        }
    }
}//