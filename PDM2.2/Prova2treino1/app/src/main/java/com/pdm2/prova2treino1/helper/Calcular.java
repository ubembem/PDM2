package com.pdm2.prova2treino1.helper;

public class Calcular {
    public static int calcularPoder(String nome){
        int poder1 = 0;
        for(int i = 0; i < nome.length(); i++){
            char letra = Character.toLowerCase(nome.charAt(i));

            if(Character.isLetter(nome.charAt(i))){
                if(letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u'){
                    poder1 += 5;
                }else{
                    poder1 += 10;
                }
            }
        }
        return poder1;
    }
}
