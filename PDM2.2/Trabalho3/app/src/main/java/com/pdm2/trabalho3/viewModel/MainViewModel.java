package com.pdm2.trabalho3.viewModel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.pdm2.trabalho3.model.Student;
import com.pdm2.trabalho3.repository.Repositorio;
import java.util.List;

public class MainViewModel extends ViewModel {
    private Repositorio repositorio;
    private MutableLiveData<List<Student>> lista;
    private MutableLiveData<String> mensagem;

    public MainViewModel() {
        this.repositorio = new Repositorio();
        lista = new MutableLiveData<>();
        mensagem = new MutableLiveData<>();
    }

    public LiveData<List<Student>> getLista() {
        return lista;
    }

    public LiveData<String> getMensagem() {
        return mensagem;
    }

    public void carregarDados() {
        repositorio.obterDados(new Repositorio.Callback() {
            @Override
            public void sucesso(List<Student> estudantes) {
                lista.postValue(estudantes);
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
}//