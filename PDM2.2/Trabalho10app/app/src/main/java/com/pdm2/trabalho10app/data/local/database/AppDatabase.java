package com.pdm2.trabalho10app.data.local.database;

import androidx.room.Database;
import androidx.room.RoomDatabase;

import com.pdm2.trabalho10app.data.local.dao.VideoDao;
import com.pdm2.trabalho10app.domain.model.Video;

@Database(entities = {Video.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    public abstract VideoDao VideoDao();
}