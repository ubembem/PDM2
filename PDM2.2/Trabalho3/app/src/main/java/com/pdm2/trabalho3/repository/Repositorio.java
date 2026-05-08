package com.pdm2.trabalho3.repository;

import android.util.Log;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.pdm2.trabalho3.model.Conexao;
import com.pdm2.trabalho3.model.Conversao;
import com.pdm2.trabalho3.model.Estudantes;
import com.pdm2.trabalho3.model.Student;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.util.ArrayList;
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
        void sucesso(List<Student> estudantes);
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
                    Log.i("JSON", "Erro antes da conversao: " + jsonString);
                    Gson gson = new Gson();
                    Type type = new TypeToken<Estudantes>(){}.getType();
                    Estudantes estudantes = gson.fromJson(jsonString, type);
                    List<Student> dadosEstudantes = estudantes.getStudents();
                    Log.i("JSON", "Erro após conversao " + dadosEstudantes.toString());
                    c.sucesso(dadosEstudantes);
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