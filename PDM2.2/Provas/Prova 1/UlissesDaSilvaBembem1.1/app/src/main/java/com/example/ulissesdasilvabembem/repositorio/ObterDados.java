package com.example.ulissesdasilvabembem.repositorio;

import android.util.Log;
import com.example.ulissesdasilvabembem.conexao.Conexao;
import com.example.ulissesdasilvabembem.conexao.Conversao;
import com.example.ulissesdasilvabembem.model.Aluno;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ObterDados {
    private static final String URL =
            "https://raw.githubusercontent.com/ubembem/DispositivosMoveis2/main/db.json";
    private ExecutorService executorService;
    public ObterDados() {
        this.executorService = Executors.newSingleThreadExecutor();
    }

    public interface Callback {
        void sucesso(List<Aluno> alunos);
        void erro(String mensagem);
    }

    public void obterDados(Callback c) {
        executorService.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    Conexao conexao = new Conexao();
                    InputStream inputStream = conexao.obterRespostaHTTP(URL);
                    if (inputStream == null) {
                        c.erro("Não foi possível conectar ao GitHub");
                        return;
                    }

                    Conversao conversao = new Conversao();
                    String jsonString = conversao.converter(inputStream);

                    if (jsonString == null || jsonString.trim().isEmpty()) {
                        c.erro("Resposta vazia do servidor");
                        return;
                    }

                    Log.i("JSON", "Recebido: " + jsonString);
                    Gson gson = new Gson();
                    Type type = new TypeToken<List<Aluno>>() {
                    }.getType();
                    List<Aluno> alunos = gson.fromJson(jsonString, type);

                    if (alunos == null || alunos.isEmpty()) {
                        c.erro("Nenhum aluno encontrado no JSON");
                        return;
                    }

                    c.sucesso(alunos);
                } catch (Exception e) {
                    Log.e("Erro ao baixar dados:", "Erro geral", e);
                    c.erro("Erro: " + e.getClass().getSimpleName() + " - " + e.getMessage());
                }
            }
        });
    }

    public void shutdown() {
        executorService.shutdown();
    }
}