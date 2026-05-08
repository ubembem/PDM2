package com.example.ulissesdasilvabembem.conexao;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class Conexao {
    public InputStream obterRespostaHTTP(String end) {
        HttpURLConnection conexao = null;
        try {
            URL url = new URL(end);
            conexao = (HttpURLConnection) url.openConnection();
            conexao.setConnectTimeout(15000);
            conexao.setReadTimeout(20000);
            conexao.setRequestMethod("GET");
//            conexao.setRequestProperty("Accept-Encoding", "identity"); //
//            conexao.setRequestProperty("User-Agent", "Android-App");   // precisei disso para acessar o servidor, mas voltou a funcionar
            conexao.connect();

            int responseCode = conexao.getResponseCode();
            if (responseCode != HttpURLConnection.HTTP_OK) {
                System.err.println("Código de resposta HTTP: " + responseCode);
                return null;
            }

            return new BufferedInputStream(conexao.getInputStream());
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}