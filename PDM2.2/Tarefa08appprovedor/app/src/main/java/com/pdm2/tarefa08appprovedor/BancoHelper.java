package com.pdm2.tarefa08appprovedor;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class BancoHelper extends SQLiteOpenHelper{
    public static final int BANCO_VERSAO = 1;
    public static final String BANCO_NOME = "meu_banco_provider.db";
    public static final String BANCO_TABELA = "contato";

    public static final String ID = "_id";
    public static final String NOME = "nome";
    public static final String TELEFONE = "telefone";

    public static final String CRIA_TABELA =
            "CREATE TABLE " + BANCO_TABELA + " (" +
                    ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    NOME + " TEXT, " +
                    TELEFONE + " TEXT)";

    public static final String DELETA_TABELA =
            "DROP TABLE IF EXISTS " + BANCO_TABELA;


    public BancoHelper(Context context)
    {
            super(context, BANCO_NOME, null, BANCO_VERSAO);
    }


    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CRIA_TABELA);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL(DELETA_TABELA);
    }
}//class
