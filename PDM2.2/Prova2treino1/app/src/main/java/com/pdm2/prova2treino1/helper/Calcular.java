package com.pdm2.prova2treino1.helper;

import com.pdm2.prova2treino1.model.Personagem;

public class Calcular {
    public static int calcularPoder(String nome){
        int poder1 = 0;
        for(int i = 0; i < nome.length(); i++){
            if(nome.charAt(i) == 'a' || nome.charAt(i) == 'e' || nome.charAt(i) == 'i' || nome.charAt(i) == 'o' || nome.charAt(i) == 'u'){
                poder1 += 5;
            }else{
                poder1 += 10;
            }
        }
        return poder1;
    }
}
