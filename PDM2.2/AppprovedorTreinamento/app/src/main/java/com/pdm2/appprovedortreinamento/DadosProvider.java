package com.pdm2.appprovedortreinamento;

import static com.pdm2.appprovedortreinamento.Banco.BANCO_TABELA;

import android.content.ContentProvider;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class DadosProvider extends ContentProvider {
    private Repositorio repositorio;
    private static final String TAG = DadosProvider.class.getSimpleName();

    public static final String AUTHORITY = "com.pdm2.appprovedortreinamento";
    public static final String PATH = "dados";

    public static final Uri CONTENT_URI =
            Uri.parse("content://" + AUTHORITY + "/" + PATH);

    private static final int CODIGO_URI_TODOS = 1;
    private static final int CODIGO_URI_ITEM = 2;
    private static final UriMatcher URI_MATCHER;
    static {
        URI_MATCHER = new UriMatcher(UriMatcher.NO_MATCH);
        URI_MATCHER.addURI(AUTHORITY, PATH, CODIGO_URI_TODOS);
        URI_MATCHER.addURI(AUTHORITY, PATH+"/#",CODIGO_URI_ITEM);
    }

    @Override
    public int delete(@NonNull Uri uri, @Nullable String selection, @Nullable String[] selectionArgs) {
        int count;
        switch (URI_MATCHER.match(uri)) {
            case CODIGO_URI_TODOS:
                count = repositorio.deletar(BANCO_TABELA, selection, selectionArgs);
                Log.i(TAG, "Registros deletados: " + count);
                break;
            case CODIGO_URI_ITEM:
                count = repositorio.deletar(BANCO_TABELA, selection, selectionArgs);
                Log.i(TAG, "Registro deletado: " + count);
                break;
            default:
                throw new IllegalArgumentException("URI inválida para delete: " + uri);
        }
        getContext().getContentResolver().notifyChange(uri, null);
        return count;
    }

    @Nullable
    @Override
    public String getType(@NonNull Uri uri) {
        switch (URI_MATCHER.match(uri)) {
            case CODIGO_URI_TODOS:
                return "vnd.android.cursor.dir/vnd." + AUTHORITY + "." + PATH;
            case CODIGO_URI_ITEM:
                return "vnd.android.cursor.item/vnd." + AUTHORITY + "." + PATH;
            default:
                throw new IllegalArgumentException("URI inválida: " + uri);
        }
    }

    @Nullable
    @Override
    public Uri insert(@NonNull Uri uri, @Nullable ContentValues values) {

        long id = repositorio.inserir(BANCO_TABELA, null, values);
        if (id > 0) {
            Uri uriID = ContentUris.withAppendedId(CONTENT_URI, id);
            getContext().getContentResolver().notifyChange(uriID, null);
            Log.i(TAG, "Dados inseridos: ID = " + id);
            return uriID;
        }
        throw new SQLException("Erro ao inserir registro em " + uri);
    }

    @Override
    public boolean onCreate() {
        repositorio = new Repositorio(getContext());
        return true;
    }

    @Nullable
    @Override
    public Cursor query(@NonNull Uri uri, @Nullable String[] projection,
                        @Nullable String selection, @Nullable String[] selectionArgs,
                        @Nullable String sortOrder) {

        Cursor cursor = repositorio.listar(BANCO_TABELA, projection, selection, selectionArgs, sortOrder);

        if (cursor != null) {
            cursor.setNotificationUri(getContext().getContentResolver(), uri);
        }
        Log.i(TAG, "Query executada");
        return cursor;
    }

    @Override
    public int update(@NonNull Uri uri, @Nullable ContentValues values,
                      @Nullable String selection, @Nullable String[] selectionArgs) {
        int count;
        switch (URI_MATCHER.match(uri)) {
            case CODIGO_URI_TODOS:
                count = repositorio.atualizar(BANCO_TABELA, values, selection, selectionArgs);
                Log.i(TAG, "Registros alterados: " + count);
                break;
            case CODIGO_URI_ITEM:
                count = repositorio.atualizar(BANCO_TABELA, values, selection, selectionArgs);
                Log.i(TAG, "Registro alterado: " + count);
                break;
            default:
                throw new IllegalArgumentException("URI inválida para update: " + uri);
        }
        getContext().getContentResolver().notifyChange(uri, null);
        return count;
    }
}//class