package com.prova2.ulissesdasilvabembem.ui.sublista;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class SubListaViewModel extends ViewModel {
    private final MutableLiveData<String> mText;

    public SubListaViewModel() {
        mText = new MutableLiveData<>();
        mText.setValue("Resultados da Seleção");
    }

    public LiveData<String> getText() {
        return mText;
    }
}
