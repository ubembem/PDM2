package com.example.imc_aula1mvvm;

public class IMC {
    public static String calcular(double peso, double altura) {
            Double valor = (peso / (altura * altura));
            if(valor <= 18.5){
                return "Magreza : " + valor.intValue();
            } else if (valor <= 24.9) {
                return "Saudavel: " + valor.intValue();
            }else if (valor <= 29.9) {
                return "Sobrepeso: " + valor.intValue();
            }else if (valor <= 34.5) {
                return "Obesidade grau I: " + valor.intValue();
            }else if (valor <= 39.5) {
                return "Obesidade grau II: " + valor.intValue();
            }else {
                return "Obesidade grau III: " + valor.intValue();
            }
    }
}
