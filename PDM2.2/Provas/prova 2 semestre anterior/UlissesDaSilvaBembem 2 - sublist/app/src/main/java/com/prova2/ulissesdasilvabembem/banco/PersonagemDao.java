package com.prova2.ulissesdasilvabembem.banco;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.prova2.ulissesdasilvabembem.model.Personagem;

import java.util.List;

@Dao
public interface PersonagemDao {
    @Query("SELECT * FROM Personagem ORDER BY id ASC")
    List<Personagem> listAll();

//    @Query("SELECT * FROM Personagem where PERSONAGEM.id =:idSelecionado")
//    List<Personagem> list2(Integer idSelecionado);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<Personagem> personagens);

    @Update
    int atualizar(Personagem p);

    @Delete
    int excluir(Personagem p);
}
