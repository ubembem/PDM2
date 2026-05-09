package com.pdm2.prova2treino1;

import android.content.Context;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.pdm2.prova2treino1.dados.Repositorio;
import com.pdm2.prova2treino1.dados.SingletonRepositorio;
import com.pdm2.prova2treino1.model.Personagem;

import java.util.ArrayList;
import java.util.List;

public class SharedViewModel extends ViewModel {
    private SingletonRepositorio repositorio;
    private MutableLiveData<List<Personagem>> lista = new MutableLiveData<>();
    private MutableLiveData<List<Personagem>> sublista = new MutableLiveData<>();
    private MutableLiveData<List<Personagem>> sublistaJogo = new MutableLiveData<>();
    private MutableLiveData<String> mensagem;

    public SharedViewModel() {
        mensagem = new MutableLiveData<>();
    }

    public LiveData<List<Personagem>> getLista() {
        return lista;
    }
    public LiveData<String> getMensagem() {
        return mensagem;
    }
    public void carregarDados() {
        List<Personagem> listaTemp = this.lista.getValue();
        if (listaTemp != null && !listaTemp.isEmpty()) {
            return;
        }
        repositorio.getRepositorio().obterDados(new Repositorio.Callback() {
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
            if(quantidade <= lista.size() && quantidade > 0){
                sublista.postValue(lista.subList(0, quantidade));
            }
        }
    }

    public void gerarSubListaJogo(int personagem1, int personagem2) {
        List<Personagem> listaTemp = this.lista.getValue();
        List<Personagem> listaJogo = new ArrayList<Personagem>();
        if (listaTemp != null && !listaTemp.isEmpty()) {
            listaJogo.add(listaTemp.get(personagem1 - 1));
            listaJogo.add(listaTemp.get(personagem2 - 1));
            sublistaJogo.postValue(listaJogo);
        }
    }

    public LiveData<List<Personagem>> getSublistaJogo() {
        return sublistaJogo;
    }
    public void inicializarRepositorio(Context context) {
        repositorio = SingletonRepositorio.getInstancia(context);
    }
}//