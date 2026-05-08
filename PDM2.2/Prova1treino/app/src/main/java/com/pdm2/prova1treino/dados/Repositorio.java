package com.pdm2.prova1treino.dados;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.pdm2.prova1treino.model.Aluno;

import java.io.InputStream;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Repositorio {
    private static final String URL = "https://raw.githubusercontent.com/ubembem/DispositivosMoveis2/refs/heads/main/prova/db.json";
    private ExecutorService executor;
    private Handler mainHandler;
    public Repositorio() {
        this.executor = Executors.newSingleThreadExecutor();
        this.mainHandler = new Handler(Looper.getMainLooper());
    }
    public interface Callback {
        void sucesso(List<Aluno> lista);
        void erro(String mensagem);
    }
    private void sucesso(Callback c, List<Aluno> lista) {
        mainHandler.post(new Runnable() {
            @Override
            public void run() {
                c.sucesso(lista);
            }
        });
    }
    private void erro(Callback c, String mensagem) {
        mainHandler.post(new Runnable() {
            @Override
            public void run() {
                c.erro(mensagem);
            }
        });
    }
    public void obterDados(Callback c) {
        executor.execute(new Runnable() {
            @Override
            public void run() {
                //tarefa da thread
                try {
                    Conexao conexao = new Conexao();
                    InputStream inputStream = conexao.obterRespostaHTTP(URL);
                    Conversao conversao = new Conversao();
                    String jsonString = conversao.converter(inputStream);
                    if (jsonString == null || jsonString.isEmpty()) {
                        erro(c, "Erro - Não existe informações disponíveis");
                        return;
                    }
                    Gson gson = new Gson();
                    Type listType = new TypeToken<List<Aluno>>(){}.getType();
                    List<Aluno> listaAlunos = gson.fromJson(jsonString, listType);
                    if (listaAlunos == null) {

                        listaAlunos = new ArrayList<>();
                    }
                    sucesso(c, listaAlunos);
                } catch (Exception e) {
                    e.printStackTrace();
                    erro(c, "Erro - Não foi possível realizar o download" + e.getMessage());
                }
            }
        });
    }//
}//class
