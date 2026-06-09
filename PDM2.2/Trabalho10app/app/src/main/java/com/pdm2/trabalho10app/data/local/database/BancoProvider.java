package com.pdm2.trabalho10app.data.local.database;

import android.content.Context;
import androidx.room.Room;
public class BancoProvider {
    private static volatile AppDatabase INSTANCE;
    public static AppDatabase getDatabase(Context context) {
        if (INSTANCE == null) {
            synchronized (BancoProvider.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "meu_banco_video"
                    ).build();
                }
            }
        }
        return INSTANCE;
    }
}
