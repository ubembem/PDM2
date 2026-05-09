package com.pdm2.prova2treino1.dao;

import androidx.room.Database;
import androidx.room.RoomDatabase;
import com.pdm2.prova2treino1.model.Personagem;

@Database(entities = {Personagem.class}, version = 1)
public abstract class Banco extends RoomDatabase {
    public abstract PersonagemDao personagemDao();
}