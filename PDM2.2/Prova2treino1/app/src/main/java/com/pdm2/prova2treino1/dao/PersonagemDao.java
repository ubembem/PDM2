package com.pdm2.prova2treino1.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;
import com.pdm2.prova2treino1.model.Personagem;
import java.util.List;

@Dao
public interface PersonagemDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void adicionar(List<Personagem> p);
    @Query("SELECT * FROM personagem ORDER BY id ASC")
    List<Personagem> listar();
    @Query("SELECT * FROM personagem WHERE id = :id")
    Personagem buscarPorId(int id);
    @Update
    int atualizar(Personagem p);
    @Delete
    int excluir(Personagem p);
}
