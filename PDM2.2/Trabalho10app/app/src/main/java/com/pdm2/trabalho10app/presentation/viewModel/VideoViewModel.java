package com.pdm2.trabalho10app.presentation.viewModel;

import android.app.Application;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.pdm2.trabalho10app.data.local.dao.VideoDao;
import com.pdm2.trabalho10app.data.local.database.BancoProvider;
import com.pdm2.trabalho10app.domain.model.Video;
import com.pdm2.trabalho10app.domain.repository.VideoRepository;
import com.pdm2.trabalho10app.domain.usecase.ObterResumosUseCase;
import com.pdm2.trabalho10app.domain.usecase.SincronizarUseCase;
import com.pdm2.trabalho10app.data.repository.VideoRepositorioImpl;

import java.util.List;

public class VideoViewModel extends AndroidViewModel {
    private VideoRepository repository;
    private LiveData<List<Video>> listaVideos;

    public VideoViewModel(Application application){
        super(application);

        VideoDao dao = BancoProvider.getDatabase(application).VideoDao();
        repository = new VideoRepositorioImpl(dao);

        new Thread(new Runnable() {
            @Override
            public void run() {
                SincronizarUseCase.sincronizar(repository);
            }
        }).start();

        listaVideos = ObterResumosUseCase.obterResumos(repository);
    }

    public LiveData<List<Video>> getListaVideosLiveData(){
        return listaVideos;
    }

    public LiveData<Video> getVideoLiveData(int id){
        return repository.buscarVideoPorId(id);
    }
}
