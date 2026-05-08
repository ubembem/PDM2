package com.prova2.ulissesdasilvabembem.banco;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.prova2.ulissesdasilvabembem.model.Personagem;
import com.prova2.ulissesdasilvabembem.model.Usuario;

@Database(entities = {Personagem.class, Usuario.class}, version = 2)
public abstract class Banco extends RoomDatabase {
    public abstract PersonagemDao getPersonagemDao();
    public abstract UsuarioDao getUsuarioDao();

    private static Banco instance;

    public static Banco getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(), Banco.class, "disney.db")
                    .allowMainThreadQueries()
                    .build();
        }
        return instance;
    }
}
