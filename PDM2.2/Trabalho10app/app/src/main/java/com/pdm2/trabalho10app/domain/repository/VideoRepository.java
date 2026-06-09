package com.pdm2.trabalho10app.domain.repository;

import androidx.lifecycle.LiveData;

import com.pdm2.trabalho10app.data.local.dao.VideoDao;
import com.pdm2.trabalho10app.data.local.provider.VideoProvider;
import com.pdm2.trabalho10app.domain.model.Video;

import java.util.List;

public interface VideoRepository {
    void sincronizarDados();
    LiveData<Video> buscarVideoPorId(int id);
    LiveData<List<Video>> buscarTodos();
}