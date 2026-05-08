package com.pdm2.trabalho6.viewModel;

import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.pdm2.trabalho6.helper.NotificationHelper;
import com.pdm2.trabalho6.model.Pessoa;
import com.pdm2.trabalho6.repository.Repositorio;
import com.pdm2.trabalho6.util.CalcularIdade;
import com.pdm2.trabalho6.util.IMC;
import com.pdm2.trabalho6.view.MainActivity;

import java.util.List;
import java.util.Objects;

public class SharedViewModel extends ViewModel {
    private final Repositorio repositorio = new Repositorio();
    private final MutableLiveData<List<Pessoa>> listaPessoas = new MutableLiveData<>();
    private final MutableLiveData<Float> mediaIMC = new MutableLiveData<>();
    private final MutableLiveData<String> mensagemErro = new MutableLiveData<>();
    private final MutableLiveData<Pessoa> pessoaMaisNova = new MutableLiveData<>();
    private final MutableLiveData<Pessoa> pessoaMaisVelha = new MutableLiveData<>();

    public LiveData<List<Pessoa>> getListaPessoas() {
        return listaPessoas;
    }

    public LiveData<Float> getMediaIMC() {
        return mediaIMC;
    }

    public LiveData<String> getMensagemErro() {
        return mensagemErro;
    }

    public void carregarDados() {
        if (listaPessoas.getValue() != null && !listaPessoas.getValue().isEmpty()) {
            return;
        }

        repositorio.obterDados(new Repositorio.Callback() {
            @Override
            public void sucesso(List<Pessoa> pessoas) {
                listaPessoas.postValue(pessoas);

                if (pessoas != null && !pessoas.isEmpty()) {
                    obterMaiorEMenorIdade(pessoas);
                    float media = IMC.calcularMediaGeralIMC(pessoas);
                    mediaIMC.postValue(media);
                }
            }

            @Override
            public void erro(String msg) {
                mensagemErro.postValue(msg);
            }
        });
    }


    public Pessoa getPessoaMaisNova() {
        return pessoaMaisNova.getValue();
    }

    public Pessoa getPessoaMaisVelha() {
        return pessoaMaisVelha.getValue();
    }

    public void obterMaiorEMenorIdade(List<Pessoa> lista) {
        if (lista == null || lista.isEmpty()) {
            return;
        }
        CalcularIdade calcularIdade = new CalcularIdade();

        List<Pessoa>  pessoasMaisNovaEvelha = calcularIdade.calcularMaiorEMenorIdade(lista);
        if (pessoasMaisNovaEvelha == null || pessoasMaisNovaEvelha.isEmpty()) {
            return;
        }
        pessoaMaisNova.postValue(pessoasMaisNovaEvelha.get(0));
        pessoaMaisVelha.postValue(pessoasMaisNovaEvelha.get(1));
    }


    @Override
    protected void onCleared() {
        super.onCleared();
        repositorio.shutdown();
    }
}