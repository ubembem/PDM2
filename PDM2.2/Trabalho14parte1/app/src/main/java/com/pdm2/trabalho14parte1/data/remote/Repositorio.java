package com.pdm2.trabalho14parte1.data.remote;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.pdm2.trabalho14parte1.data.local.database.BancoHelper;
import com.pdm2.trabalho14parte1.data.local.entity.Pessoa;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Repositorio {
    private static final String URL = "https://raw.githubusercontent.com/ubembem/DB/refs/heads/main/Trabalho14/db.json";
    private ExecutorService executor;
    private Handler mainHandler;

    public Repositorio() {
        this.executor = Executors.newSingleThreadExecutor();
        this.mainHandler = new Handler(Looper.getMainLooper());
    }

    public void shutdown() {
        executor.shutdown();
    }

    public interface Callback{
        void sucesso(List<Pessoa> pessoaList);
        void erro(String mensagem);
    }//

    private void sucesso(Callback c, List<Pessoa> pessoaList){
        mainHandler.post(new Runnable() {
            @Override
            public void run() {
                c.sucesso(pessoaList);
            }
        });
    }//

    private void erro(Callback c, String mensagem){
        mainHandler.post(new Runnable() {
            @Override
            public void run() {
                c.erro(mensagem);
            }
        });
    }//

    public void obterDados(Callback c){
        executor.execute(new Runnable() {
            @Override
            public void run() {
                Conexao conexao = new Conexao();
                try {

                    InputStream inputStream = conexao.obterRespostaHTTP(URL);
                    Conversao conversao = new Conversao();
                    String jsonString = conversao.converter(inputStream);
                    if (jsonString == null || jsonString.isEmpty()) {
                        erro(c, "Resposta vazia");
                        return;
                    }
                    Log.i("JSON", "Recebido: " + jsonString);
                    Gson gson = new Gson();
                    Type type = new TypeToken<List<Pessoa>>(){}.getType();
                    List<Pessoa> dados = gson.fromJson(jsonString, type);
                    if(dados != null){
                        sucesso(c, dados);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    erro(c,"erro ao baixar: "+e.getMessage());
                }finally {
                    conexao.fechar();
                }
            }
        });
    }//
}//class