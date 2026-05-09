package com.pdm2.prova2treino1.dao;

import android.content.Context;
import androidx.room.Room;

public class BancoProvider {
    private static volatile Banco INSTANCE;
    public static Banco getDatabase(Context context) {
        if (INSTANCE == null) {
            synchronized (BancoProvider.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            Banco.class,
                            "meu_banco"
                    ).build();
                }
            }
        }
        return INSTANCE;
    }
}
