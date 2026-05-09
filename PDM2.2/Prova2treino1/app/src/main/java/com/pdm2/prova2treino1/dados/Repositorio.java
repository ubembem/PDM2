package com.pdm2.prova2treino1.dados;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.pdm2.prova2treino1.dao.Banco;
import com.pdm2.prova2treino1.dao.BancoProvider;
import com.pdm2.prova2treino1.dao.PersonagemDao;
import com.pdm2.prova2treino1.model.Data;
import com.pdm2.prova2treino1.model.Personagem;

import java.io.InputStream;
import java.lang.reflect.Type;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Repositorio {
    private static final String URL = "https://api.disneyapi.dev/character";
    private ExecutorService executor;
    private Handler mainHandler;
    private Banco banco;
    private PersonagemDao personagemDao;

    public Repositorio(Context context) {
        this.executor = Executors.newSingleThreadExecutor();
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.banco = BancoProvider.getDatabase(context);
        this.personagemDao = banco.personagemDao();
    }
    public interface Callback{
        void sucesso(List<Personagem> personagens);
        void erro(String mensagem);
    }//
    private void sucesso(Callback c, List<Personagem> personagens){
        mainHandler.post(new Runnable() {
            @Override
            public void run() {
                c.sucesso(personagens);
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
                try {
                    Conexao conexao = new Conexao();
                    InputStream inputStream = conexao.obterRespostaHTTP(URL);
                    Conversao conversao = new Conversao();
                    String jsonString = conversao.converter(inputStream);
                    Log.i("JSON", "Convertido: " + jsonString);
                    if (jsonString == null || jsonString.isEmpty()) {
                        erro(c, "Resposta vazia");
                        return;
                    }

                    Gson gson = new Gson();
                    Type type = new TypeToken<Data>(){}.getType();
                    Data dados = gson.fromJson(jsonString, type);
                    List<Personagem> itens = dados.getData();
                    if(itens!=null && !itens.isEmpty()){
                        personagemDao.adicionar(itens);
                    }
                    sucesso(c, personagemDao.listar());
                } catch (Exception e) {
                    e.printStackTrace();
                    erro(c,"erro ao baixar: "+e.getMessage());
                }
            }
        });
    }//

    public void shutdown() {
        executor.shutdown();
    }
}//class
