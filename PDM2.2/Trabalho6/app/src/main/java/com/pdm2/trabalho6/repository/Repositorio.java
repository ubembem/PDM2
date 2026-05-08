package com.pdm2.trabalho6.repository;

import android.util.Log;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.pdm2.trabalho6.model.Conexao;
import com.pdm2.trabalho6.model.Conversao;
import com.pdm2.trabalho6.model.Pessoa;
import com.pdm2.trabalho6.model.Pessoas;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Repositorio {
    private static final String URL = "https://my-json-server.typicode.com/ubembem/DispositivosMoveis2/db";
    private ExecutorService executor;
    public Repositorio() {
        executor = Executors.newSingleThreadExecutor();
    }
    public interface Callback {
        void sucesso(List<Pessoa> pessoas);
        void erro(String mensagem);
    }
    public void obterDados(Callback c) {
        executor.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    Conexao conexao = new Conexao();
                    InputStream inputStream = conexao.obterRespostaHTTP(URL);
                    Conversao conversao = new Conversao();
                    String jsonString = conversao.converter(inputStream);
                    if (jsonString == null || jsonString.isEmpty()) {
                        c.erro("Resposta vazia");
                        return;
                    }
                    Gson gson = new Gson();
                    Type type = new TypeToken<Pessoas>(){}.getType();
                    Pessoas pessoas = gson.fromJson(jsonString, type);
                    List<Pessoa> dadosPessoas = pessoas.getPessoas();
                    Log.i("JSON", "Erro após conversao " + dadosPessoas.toString());
                    c.sucesso(dadosPessoas);
                } catch (Exception e) {
                    e.printStackTrace();
                    c.erro("Erro ao baixar dados ou formato: " + e.getMessage());
                }
            }
        });
    }
    public void shutdown() {
        executor.shutdown();
    }
}