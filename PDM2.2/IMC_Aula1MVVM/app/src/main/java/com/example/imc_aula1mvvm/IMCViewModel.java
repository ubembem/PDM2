package com.example.imc_aula1mvvm;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class IMCViewModel extends ViewModel {
    private MutableLiveData<String> resultado;

    public IMCViewModel() {
        this.resultado = new MutableLiveData<>();
    }

    public MutableLiveData<String> getResultado(){
        return resultado;
    }

    public void calcular(double peso, double altura){
        String imc = IMC.calcular(peso, altura);
        resultado.postValue(String.valueOf(imc));
    }
}
