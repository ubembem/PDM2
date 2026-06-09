package com.pdm2.trabalho10app.domain.usecase;

import androidx.lifecycle.LiveData;
import com.pdm2.trabalho10app.domain.model.Video;
import com.pdm2.trabalho10app.domain.repository.VideoRepository;

import java.util.List;

public class ObterResumosUseCase {
    public static LiveData<List<Video>> obterResumos(VideoRepository repository){
        return repository.buscarTodos();
    }
}