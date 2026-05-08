package com.pdm2.navdrawer10022026.viewModel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.pdm2.navdrawer10022026.model.Student;
import com.pdm2.navdrawer10022026.repository.Repositorio;
import com.pdm2.navdrawer10022026.util.CalcularMedia;
import java.util.List;

public class SharedViewModel extends ViewModel {
    private final Repositorio repositorio = new Repositorio();
    private final MutableLiveData<List<Student>> listaAlunos = new MutableLiveData<>();
    private final MutableLiveData<Float> mediaTurma = new MutableLiveData<>();
    private final MutableLiveData<String> mensagemErro = new MutableLiveData<>();

    public LiveData<List<Student>> getListaAlunos() {
        return listaAlunos;
    }

    public LiveData<Float> getMediaTurma() {
        return mediaTurma;
    }

    public LiveData<String> getMensagemErro() {
        return mensagemErro;
    }

    public void carregarDados() {
        if (listaAlunos.getValue() != null && !listaAlunos.getValue().isEmpty()) {
            return;
        }

        repositorio.obterDados(new Repositorio.Callback() {
            @Override
            public void sucesso(List<Student> estudantes) {
                listaAlunos.postValue(estudantes);

                if (estudantes != null && !estudantes.isEmpty()) {
                    float media = CalcularMedia.calcularMediaGeralTurma(estudantes);
                    mediaTurma.postValue(media);
                }
            }

            @Override
            public void erro(String msg) {
                mensagemErro.postValue(msg);
            }
        });
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        repositorio.shutdown();
    }
}