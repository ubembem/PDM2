package com.example.ulissesdasilvabembem.conexao;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class Conversao {
    public String converter(InputStream inputStream) {
        if (inputStream == null) return null;

        StringBuilder stringBuilder = new StringBuilder();
        try (BufferedReader bufferedReader =
                     new BufferedReader(new InputStreamReader(inputStream, "UTF-8"))) {

            String linha;
            while ((linha = bufferedReader.readLine()) != null) {
                stringBuilder.append(linha).append("\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }

        String resultado = stringBuilder.toString().trim();
        return resultado.isEmpty() ? null : resultado;
    }
}