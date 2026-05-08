package com.pdm2.trabalho3.viewModel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.pdm2.trabalho3.model.Student;
import com.pdm2.trabalho3.repository.Repositorio;
import com.pdm2.trabalho3.util.CalcularMedia;
import java.util.ArrayList;
import java.util.List;

public class SegundaTelaViewModel extends ViewModel {
    private Repositorio repositorio;
    private MutableLiveData<List<Student>> lista;
    private MutableLiveData<Float> mediaTurma;
    private MutableLiveData<String> mensagem;

    public SegundaTelaViewModel() {
        repositorio = new Repositorio();
        lista = new MutableLiveData<>();
        mediaTurma = new MutableLiveData<>();
        mensagem = new MutableLiveData<>();
    }

    public LiveData<List<Student>> getLista() {
        return lista;
    }

    public LiveData<Float> getMediaTurma() {
        return mediaTurma;
    }

    public LiveData<String> getMensagem() {
        return mensagem;
    }

    public void receberDadosDaTelaAnterior(List<Student> estudantes) {
        if (estudantes != null && !estudantes.isEmpty()) {
            float media = CalcularMedia.calcularMediaGeralTurma(estudantes);
            lista.setValue(estudantes);
            mediaTurma.setValue(media);
        } else {
            lista.setValue(new ArrayList<>());
            mediaTurma.setValue(0f);
        }
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        repositorio.shutdown();
    }
}
