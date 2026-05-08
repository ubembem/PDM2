package com.pdm2.trabalho6.viewModel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class MediaViewModel extends ViewModel {
    private final MutableLiveData<String> mediaIMC = new MutableLiveData<>();
    private final MutableLiveData<String> mensagemErro = new MutableLiveData<>();

    public LiveData<String> getMediaIMC() {
        return mediaIMC;
    }

    public void setMediaIMC(String media) {
        mediaIMC.postValue(media);
    }

    public LiveData<String> getMensagemErro() {
        return mensagemErro;
    }

    public void setMensagemErro(String mensagem) {
        mensagemErro.postValue(mensagem);
    }

    @Override
    protected void onCleared() {
        super.onCleared();
    }
}