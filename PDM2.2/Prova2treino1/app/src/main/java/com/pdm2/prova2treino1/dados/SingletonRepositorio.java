package com.pdm2.prova2treino1.dados;

import android.content.Context;

public class SingletonRepositorio {
    private static SingletonRepositorio instancia;
    private Repositorio repositorio;
    private SingletonRepositorio(Context context){
        this.repositorio = new Repositorio(context);
    }
    public static SingletonRepositorio getInstancia(Context context){
        if(instancia == null){
            instancia = new SingletonRepositorio(context);
        }
        return instancia;
    }
    public Repositorio getRepositorio(){
        return repositorio;
    }
    public void shutdown(){
        repositorio.shutdown();
    }
}
