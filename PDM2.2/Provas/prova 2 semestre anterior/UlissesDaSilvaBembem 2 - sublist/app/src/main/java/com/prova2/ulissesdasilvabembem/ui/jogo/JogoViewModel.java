package com.prova2.ulissesdasilvabembem.ui.jogo;

import android.app.Application;
import android.text.Editable;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.prova2.ulissesdasilvabembem.banco.UsuarioBanco;
import com.prova2.ulissesdasilvabembem.model.Personagem;
import com.prova2.ulissesdasilvabembem.model.Usuario;
import java.util.ArrayList;
import java.util.List;
import kotlinx.coroutines.CoroutineScope;

public class JogoViewModel extends ViewModel {
    private final MutableLiveData<List<Usuario>> usuarios = new MutableLiveData<>();
    private UsuarioBanco usuarioBanco;
    private final MutableLiveData<List<Personagem>> sublistaDePersonagens = new MutableLiveData<>();
    public LiveData<List<Personagem>> getSublistaDePersonagens() {
        return sublistaDePersonagens;
    }

    public void prepararSublistaJogo(List<Personagem> listaCompleta, int personagem1, int personagem2) {
        if (listaCompleta != null) {
            List<Personagem> filtrados = new ArrayList<>();
            filtrados.add(listaCompleta.get(personagem1));
            filtrados.add(listaCompleta.get(personagem2));
            sublistaDePersonagens.setValue(filtrados);
        }
    }

//    public LiveData<List<Usuario>> getUsuarios() {
//        return usuarios;
//    }

//    public void carregarDadosDoBanco() {
//        List<Usuario> lista = usuarioBanco.buscarTodosDoBanco();
//        usuarios.setValue(lista);
//    }

    public void salvarUsuario(Usuario usuario) {
        if(usuario != null){
            usuarioBanco.salvarNoBanco(usuario);
        }else{
            Log.i("TAGUSUARIO", "Erro ao salvar");
        }
    }
}