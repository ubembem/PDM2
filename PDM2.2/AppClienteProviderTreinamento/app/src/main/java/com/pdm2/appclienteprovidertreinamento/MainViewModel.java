package com.pdm2.appclienteprovidertreinamento;

import android.app.Application;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.List;

public class MainViewModel extends AndroidViewModel {
    private final Repositorio repositorio;
    private MutableLiveData<List<Contato>> contatos = new MutableLiveData<>();
    public MainViewModel(Application application) {
        super(application);
        repositorio = new Repositorio(application);
    }

    public void adicionarContato(Contato contato) {
        repositorio.adicionarContato(contato);
    }

    public LiveData<List<Contato>> getContatos() {
        return contatos;
    }

    public void atualizarContatos() {
        contatos = repositorio.listarContatos();
    }

    public void excluirContato(Contato contato) {
        repositorio.excluirContato(contato);
    }

    public void atualizarContato(Contato contato) {
        repositorio.atualizarContato(contato);
        }

    public Contato buscarContatoPorId(long id) {
        return repositorio.buscarContatoPorId(id);
    }

}
