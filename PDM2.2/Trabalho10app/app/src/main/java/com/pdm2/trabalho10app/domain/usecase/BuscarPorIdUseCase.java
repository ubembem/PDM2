package com.pdm2.trabalho10app.domain.usecase;

import androidx.lifecycle.LiveData;

import com.pdm2.trabalho10app.domain.model.Video;
import com.pdm2.trabalho10app.domain.repository.VideoRepository;

public class BuscarPorIdUseCase {
    public static LiveData<Video> buscarPorId(VideoRepository repository, int id){
        return repository.buscarVideoPorId(id);
    }
}