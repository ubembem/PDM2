package com.pdm2.trabalho14parte1.presentation.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.pdm2.trabalho14parte1.data.local.entity.Pessoa;
import com.pdm2.trabalho14parte1.data.local.repository.Repository;
import java.util.List;

public class MainViewModel extends AndroidViewModel {
    private Repository repositorio;
    private MutableLiveData<List<Pessoa>> lista;
    private MutableLiveData<String> mensagem;

    public MainViewModel(Application application) {
        super(application);
        this.repositorio = new Repository(application);
        lista = new MutableLiveData<>();
        mensagem = new MutableLiveData<>();
    }

    public LiveData<List<Pessoa>> getLista() {
        return lista;
    }

    public LiveData<String> getMensagem() {
        return mensagem;
    }

    public void carregarDados() {
        try{
            List<Pessoa> listaTemporaria = repositorio.obterListaDePessoas();
            lista.postValue(listaTemporaria);
        } catch (RuntimeException e) {
            mensagem.postValue("Erro ao ler os dados do banco!" + e.getMessage());
        }
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        repositorio.close();
    }
}//