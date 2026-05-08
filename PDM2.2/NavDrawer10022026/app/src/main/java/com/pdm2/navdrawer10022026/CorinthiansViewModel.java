package com.pdm2.navdrawer10022026;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class CorinthiansViewModel extends ViewModel {
    private MutableLiveData<String> texto;

    public CorinthiansViewModel(){
        texto = new MutableLiveData<>();
        texto.setValue("8 vitórias");
    }


    public MutableLiveData<String> getTexto() {
        return texto;
    }
}
