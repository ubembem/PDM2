package com.pdm2.appprovedortreinamento;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

public class Repositorio {
    private final SQLiteDatabase banco;

    public Repositorio(Context context) {
        try (Banco banco = new Banco(context)) {
            this.banco = banco.getWritableDatabase();
        }
    }

    public int deletar(String bancoTabela, String selection, String[] selectionArgs) {
        return banco.delete(bancoTabela, selection, selectionArgs);
    }

    public long inserir(String bancoTabela, String nullColumnHack, ContentValues values) {
        return banco.insert(bancoTabela, nullColumnHack, values);
    }

    public int atualizar(String bancoTabela, ContentValues values, String selection, String[] selectionArgs) {
        return banco.update(bancoTabela, values, selection, selectionArgs);
    }

    public Cursor listar(String bancoTabela, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        return banco.query(bancoTabela, projection, selection, selectionArgs, null, null, sortOrder);
    }

    public SQLiteDatabase getBanco() {
        return banco;
    }

    public void fechar() {
        banco.close();
    }
}
