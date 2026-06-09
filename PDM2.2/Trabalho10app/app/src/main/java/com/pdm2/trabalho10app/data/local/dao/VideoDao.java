package com.pdm2.trabalho10app.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.pdm2.trabalho10app.domain.model.Video;

import java.util.List;
@Dao
public interface VideoDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void inserirVideos(List<Video> lista);

    @Query("SELECT * FROM videos")
    LiveData<List<Video>> buscarTodosVideos();

    @Query("SELECT * FROM videos WHERE id = :id")
    LiveData<Video> bucarPorID(int id);

    @Update
    int atualizar(Video video);
    @Delete
    int excluir(Video video);
}
