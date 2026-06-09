package com.pdm2.trabalho14parte1.data.remote;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
public class Conexao {
    HttpURLConnection conexao = null;
    public InputStream obterRespostaHTTP(String end) {

        try {
            URL url = new URL(end);
            conexao = (HttpURLConnection) url.openConnection();
            conexao.setRequestMethod("GET");
            conexao.connect();
            return new BufferedInputStream(conexao.getInputStream());
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void fechar() {
        if(conexao != null){
            conexao.disconnect();
        }
    }
}