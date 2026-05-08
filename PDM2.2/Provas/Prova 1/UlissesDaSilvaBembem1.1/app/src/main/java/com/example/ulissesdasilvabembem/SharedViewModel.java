package com.example.ulissesdasilvabembem;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.ulissesdasilvabembem.Aux.CalculoAluno;
import com.example.ulissesdasilvabembem.model.Aluno;
import com.example.ulissesdasilvabembem.repositorio.ObterDados;
import java.util.List;
public class SharedViewModel extends ViewModel {
    private ObterDados repository;
    private MutableLiveData<List<Aluno>> alunosLiveData;
    private MutableLiveData<String> mensagemLiveData;
    private final MutableLiveData<Aluno> alunoSelecionado = new MutableLiveData<>();
    private final MutableLiveData<Double> percentualAcerto = new MutableLiveData<>();
    private CalculoAluno calculoAluno = new CalculoAluno();

    public SharedViewModel() {
        this.repository = new ObterDados();
        this.alunosLiveData = new MutableLiveData<>();
        this.mensagemLiveData = new MutableLiveData<>();
        carregarDados();
    }
    public LiveData<List<Aluno>> getAlunosLiveData() {
        return alunosLiveData;
    }
    public LiveData<String> getMensagem() {
        return mensagemLiveData;
    }

    public void carregarDados() {
        if (alunosLiveData.getValue() != null) {
            return;
        }
        repository.obterDados(new ObterDados.Callback() {
            @Override
            public void sucesso(List<Aluno> alunos) {
                alunosLiveData.postValue(alunos);
            }
            @Override
            public void erro(String mensagem) {
                mensagemLiveData.postValue(mensagem);
            }
        });
    }

    public LiveData<Aluno> getAlunoSelecionado() {
        return alunoSelecionado;
    }

    public LiveData<Double> getPercentualAcerto() {
        return percentualAcerto;
    }

    public void consultarPorNumero(int numero) {
        List<Aluno> lista = alunosLiveData.getValue();
        if (lista == null || lista.isEmpty()) {
            alunoSelecionado.postValue(null);
            return;
        }

        for (Aluno aluno : lista) {
            if (aluno.getNumber() == numero) {
                alunoSelecionado.postValue(aluno);
                double percentual = calculoAluno.calcularPercentual(aluno);
                percentualAcerto.postValue(percentual);
                return;
            }
        }
        alunoSelecionado.postValue(null);
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        repository.shutdown();
    }
}
