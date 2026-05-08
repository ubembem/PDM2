package com.example.appgsonhttp_01;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.InputStream;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import javax.security.auth.callback.Callback;

public class Repositorio {
    private static final String URL = "https://jsonplaceholder.typicode.com/posts";
    private ExecutorService executor;
    private Handler mainHandler;
    public Repositorio() {
        this.executor = Executors.newSingleThreadExecutor();
        this.mainHandler = new Handler(Looper.getMainLooper());
    }
    public interface Callback{
        void sucesso(List<String> items);
        void erro(String mensagem);
    }
    private void sucesso(Callback c, List<String> itens){
        mainHandler.post(new Runnable() {
            @Override
            public void run() {
                c.sucesso(itens);
            }
        });
    }

    private void erro(Callback c, String mensagem){
        mainHandler.post(new Runnable() {
            @Override
            public void run() {
                c.erro(mensagem);
            }
        });
    }

    public void obterDados(Callback c){
        executor.execute(new Runnable() {
            @Override
            public void run() {
                //tarefa da thread
                try {
                    Conexao conexao = new Conexao();
                    InputStream inputStream = conexao.obterRespostaHTTP(URL);
                    Conversao conversao = new Conversao();
                    String jsonString = conversao.converter(inputStream);
                    Log.i(Repositorio.class.getName(), jsonString);
                    if(jsonString == null){
                        erro(c,"a lista está vazia");
                        return;
                    }
                    Gson gson = new Gson();
                    Type type = new TypeToken<List<Item>>() {
                    }.getType();
                    List<Item> dados = gson.fromJson(jsonString, type);
                    List<String> itens = new ArrayList<>();
                    for (Item i : dados) {
                        itens.add(i.toString());
                    }
                    sucesso(c, itens);
                }
                catch (Exception e){
                    e.printStackTrace();
                    erro(c,"erro no download-->"+e.getMessage());
                }
            }
        });
    }//

}//class
