package com.pdm2.trabalho14parte1.provider;

import android.content.ContentProvider;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.SQLException;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.pdm2.trabalho14parte1.data.local.repository.Repository;

import java.util.Objects;
public class DadosProvider extends ContentProvider {
    private Repository repository;
    private static final String TAG = DadosProvider.class.getSimpleName();
    public static final String AUTHORITY = "com.pdm2.trabalho14parte1.provider";
    public static final String PATH = "dados";
    public static final String ID = "_id";
    public static final String NOME = "nome";
    public static final String ANO_NASC = "ano_nasc";
    public static final String ALTURA = "altura";
    public static final String PESO = "peso";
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
    @Override
    public boolean onCreate() {
        Context context = getContext();
        repository = new Repository(context);
        if (repository.isDBOpen()) {
            Log.i(TAG, "Provedor criado com sucesso");
            return true;
        }
        return false;
    }
    @Override
    public int delete(@NonNull Uri uri, @Nullable String selection, @Nullable String[] selectionArgs) {
        int count;
        switch (URI_MATCHER.match(uri)) {
            case CODIGO_URI_TODOS:
                count = repository.executeDelete(selection, selectionArgs, TAG);
                break;
            default:
                throw new IllegalArgumentException("URI inválida para delete: " + uri);
        }
        Objects.requireNonNull(getContext()).getContentResolver().notifyChange(uri, null);
        return count;
    }
    @Nullable
    @Override
    public Uri insert(@NonNull Uri uri, @Nullable ContentValues values) {
        long id = repository.executeInsert(values, TAG);
        if (id > 0) {
            Uri uriID = ContentUris.withAppendedId(CONTENT_URI, id);
            Objects.requireNonNull(getContext()).getContentResolver().notifyChange(uriID, null);
            Log.i(TAG, "Dados inseridos: ID = " + id);
            return uriID;
        }
        throw new SQLException("Erro ao inserir registro em " + uri);
    }
    @Nullable
    @Override
    public Cursor query(@NonNull Uri uri, @Nullable String[] projection,
                        @Nullable String selection, @Nullable String[] selectionArgs,
                        @Nullable String sortOrder) {
        Cursor cursor = repository.generateQuery(projection, selection, selectionArgs, sortOrder);
        if (cursor != null) {
            cursor.setNotificationUri(Objects.requireNonNull(getContext()).getContentResolver(), uri);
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
                count = repository.executeUpdate(values, selection, selectionArgs);
                Log.i(TAG, "Registros alterados: " + count);
                break;
            default:
                throw new IllegalArgumentException("URI inválida para update: " + uri);
        }
        Objects.requireNonNull(getContext()).getContentResolver().notifyChange(uri, null);
        return count;
    }
}
