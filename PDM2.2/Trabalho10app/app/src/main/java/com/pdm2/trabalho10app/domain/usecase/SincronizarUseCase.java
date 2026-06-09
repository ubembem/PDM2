package com.pdm2.trabalho10app.domain.usecase;

import com.pdm2.trabalho10app.domain.repository.VideoRepository;

public class SincronizarUseCase {
    public static void sincronizar(VideoRepository repository){
        repository.sincronizarDados();
    }
}
