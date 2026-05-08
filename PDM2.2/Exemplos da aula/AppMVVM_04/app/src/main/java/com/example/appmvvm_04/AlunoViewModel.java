package com.example.appmvvm_04;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.List;

public class AlunoViewModel extends ViewModel {
    private MutableLiveData<List<Aluno>> listaAlunos = new MutableLiveData<>();

    public AlunoViewModel() {
        carregar();
    }

    private void carregar() {
        listaAlunos.setValue(AlunoRepositorio.obterDadosAlunos());
    }

    public LiveData<List<Aluno>> getListaAlunos() {
        return listaAlunos;
    }
}
