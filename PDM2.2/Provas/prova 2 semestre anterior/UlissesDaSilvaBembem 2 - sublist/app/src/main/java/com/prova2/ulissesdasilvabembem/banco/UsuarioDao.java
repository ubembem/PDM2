package com.prova2.ulissesdasilvabembem.banco;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;
import com.prova2.ulissesdasilvabembem.model.Usuario;
import java.util.List;

@Dao
public interface UsuarioDao {
    @Query("SELECT * FROM Usuario ORDER BY id ASC")
    List<Usuario> listAll();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<Usuario> usuarios);

    @Insert
    void insert(Usuario u);

    @Update
    int atualizar(Usuario u);

    @Delete
    int excluir(Usuario u);
}
