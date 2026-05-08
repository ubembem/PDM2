package com.pdm2.trabalho6.util;

import android.util.Log;

import com.pdm2.trabalho6.model.Pessoa;

import java.util.List;

public class IMC {
    public static String calcularIndiceCategoriaIMC(double peso, double altura) {
            Double valor = (peso / (altura * altura));
            if(valor <= 18.5){
                return "IMC: " + valor.intValue() + "\nCategoria: Magreza";
            } else if (valor <= 24.9) {
                return  "IMC: " + valor.intValue() + "\nCategoria: Saudavel";
            }else if (valor <= 29.9) {
                return "IMC: " +  valor.intValue() +"\nCategoria: Sobrepeso";
            }else if (valor <= 34.5) {
                return "IMC: " + valor.intValue() + "\nCategoria: Obesidade grau I";
            }else if (valor <= 39.5) {
                return "IMC: " + valor.intValue() + "\nCategoria: Obesidade grau II";
            }else {
                return "IMC: " + valor.intValue() + "\nCategoria: Obesidade grau III";
            }
    }

    public static float calcularMediaGeralIMC(List<Pessoa> pessoas) {
        if (pessoas == null || pessoas.isEmpty()) {
            return 0f;
        }

        float somaDosIMCs = 0f;
        int count = 0;

        for (Pessoa p : pessoas) {
            float imcAtual = p.getMassa() / (p.getAltura() * p.getAltura());
            somaDosIMCs += imcAtual;
            count++;
            Log.d("IMC", "Pessoa: " + p.getNome() + " - IMC: " + imcAtual);
        }

        if (count > 0){
            Log.d("IMC", "IMC: " + somaDosIMCs/count);
            return somaDosIMCs / count;
        }else{
            return 0f;
        }
    }
}
