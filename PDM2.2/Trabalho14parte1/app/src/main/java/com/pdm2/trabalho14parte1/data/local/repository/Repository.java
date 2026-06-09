package com.pdm2.trabalho14parte1.data.local.repository;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQueryBuilder;
import android.util.Log;
import androidx.annotation.Nullable;

import com.pdm2.trabalho14parte1.data.local.database.BancoHelper;
import com.pdm2.trabalho14parte1.data.local.entity.Pessoa;

import java.util.ArrayList;
import java.util.List;

public class Repository {
    private BancoHelper bancoHelper;
    private SQLiteDatabase database;
    public Repository(Context context) {
        bancoHelper = new BancoHelper(context);
        database = bancoHelper.getWritableDatabase();
    }
    public void close() {
        bancoHelper.close();
    }
    public boolean isDBOpen() {
        return database != null;
    }
    public int executeDelete(@Nullable String selection, @Nullable String[] selectionArgs, String TAG) {
        int count = database.delete(BancoHelper.BANCO_TABELA, selection, selectionArgs);
        Log.i(TAG, "Registros deletados: " + count);
        return count;
    }
    public long executeInsert(@Nullable ContentValues values, String TAG) {
        return database.insert(BancoHelper.BANCO_TABELA, null, values);
    }
    public Cursor generateQuery(@Nullable String[] projection,
                                @Nullable String selection, @Nullable String[] selectionArgs,
                                @Nullable String sortOrder) {
        SQLiteQueryBuilder sqb = new SQLiteQueryBuilder();
        sqb.setTables(BancoHelper.BANCO_TABELA);
        return sqb.query(database, projection, selection, selectionArgs,
                null, null, sortOrder);
    }
    public int executeUpdate(@Nullable ContentValues values, @Nullable String selection, @Nullable String[] selectionArgs) {
        return database.update(BancoHelper.BANCO_TABELA, values, selection, selectionArgs);
    }

    public List<Pessoa> obterListaDePessoas() {
        List<Pessoa> listaTemporaria = new ArrayList<>();

        Cursor cursor = generateQuery(null, null, null, null);

        if (cursor != null) {
            while (cursor.moveToNext()) {
                String nome = cursor.getString(cursor.getColumnIndexOrThrow(BancoHelper.NOME));
                int ano = cursor.getInt(cursor.getColumnIndexOrThrow(BancoHelper.ANO_NASC));
                float altura = cursor.getFloat(cursor.getColumnIndexOrThrow(BancoHelper.ALTURA));
                float peso = cursor.getFloat(cursor.getColumnIndexOrThrow(BancoHelper.PESO));

                listaTemporaria.add(new Pessoa(nome, ano, altura, peso));
            }
            cursor.close();
        }
        return listaTemporaria;
    }
}
