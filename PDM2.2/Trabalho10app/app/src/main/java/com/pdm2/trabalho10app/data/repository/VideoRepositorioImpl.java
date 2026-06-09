package com.pdm2.trabalho10app.data.repository;

import androidx.lifecycle.LiveData;
import com.pdm2.trabalho10app.data.local.dao.VideoDao;
import com.pdm2.trabalho10app.data.local.provider.VideoProvider;
import com.pdm2.trabalho10app.domain.model.Video;
import com.pdm2.trabalho10app.domain.repository.VideoRepository;
import java.util.List;

public class VideoRepositorioImpl implements VideoRepository {
    private final VideoDao videoDao;

    public VideoRepositorioImpl(VideoDao dao){
        this.videoDao = dao;
    }

    @Override
    public void sincronizarDados(){
        List<Video> lista = VideoProvider.obterDadosDosVideos();
        videoDao.inserirVideos(lista);
    }

    @Override
    public LiveData<Video> buscarVideoPorId(int id){
        return videoDao.bucarPorID(id);
    }

    @Override
    public LiveData<List<Video>> buscarTodos(){
        return videoDao.buscarTodosVideos();
    }
}