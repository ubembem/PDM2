package com.pdm2.prova1treino.viewModel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.pdm2.prova1treino.dados.Repositorio;
import com.pdm2.prova1treino.model.Aluno;
import java.util.List;

public class MainViewModel {
    private final MutableLiveData<List<Aluno>> listaAlunos = new MutableLiveData<>();
    private final MutableLiveData<String> mensagemErro = new MutableLiveData<>();
    private final Repositorio repositorio = new Repositorio();
    public LiveData<List<Aluno>> getListaAlunos() {
        return listaAlunos;
    }
    public LiveData<String> getMensagemErro() {
        return mensagemErro;
    }
    public void carregarDadosDoRepositorio() {
        repositorio.obterDados(new Repositorio.Callback() {
            @Override
            public void sucesso(List<Aluno> lista) {
                listaAlunos.setValue(lista);
            }
            @Override
            public void erro(String mensagem) {
                mensagemErro.setValue(mensagem);
            }
        });
    }
}