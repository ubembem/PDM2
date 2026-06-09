package com.pdm2.tarefa08appprovedor;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

public class Repositorio {
    private SQLiteDatabase banco;

    public Repositorio(Context context){
        BancoHelper bancoHelper = new BancoHelper(context);
        banco = bancoHelper.getWritableDatabase();
    }

    public Cursor listar(){
        return banco.query(BancoHelper.BANCO_TABELA, null, null, null,
                null, null, null);
    }

    public long inserir(ContentValues values){
        return banco.insert(BancoHelper.BANCO_TABELA, null, values);
    }

    public int atualizar(ContentValues values, String where, String[] args){
        return banco.update(BancoHelper.BANCO_TABELA, values, where, args);
    }

    public int deletar(String where, String[] args){
        return banco.delete(BancoHelper.BANCO_TABELA, where, args);
    }
}
