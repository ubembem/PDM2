package com.pdm2.dadosprovider;

import android.content.ContentProvider;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class DadosProvider extends ContentProvider {
    private static final int BANCO_VERSAO = 1;
    private static final String BANCO_NOME = "meu_banco.db";
    private static final String BANCO_TABELA = "contato";

    public static final String ID = "_id";
    public static final String NOME = "nome";
    public static final String TELEFONE = "telefone";

    private static final String CRIA_TABELA =
            "CREATE TABLE " + BANCO_TABELA + " (" +
                    ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    NOME + " TEXT, " +
                    TELEFONE + " TEXT)";

    private static final String DELETA_TABELA =
            "DROP TABLE IF EXISTS " + BANCO_TABELA;

    private SQLiteDatabase banco;
    private static final String TAG = DadosProvider.class.getSimpleName();

    public static final String AUTHORITY = "com.example.dadosprovider_05052026";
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

    //classe interna auxiliar
    private static class BancoHelper extends SQLiteOpenHelper {
        BancoHelper(Context context) {

            super(context, BANCO_NOME, null, BANCO_VERSAO);
        }

        @Override
        public void onCreate(SQLiteDatabase db) {
            db.execSQL(CRIA_TABELA);
        }

        @Override
        public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
            db.execSQL(DELETA_TABELA);
            onCreate(db);
        }
    }//cria o banco

    @Override
    public int delete(@NonNull Uri uri, @Nullable String selection, @Nullable String[] selectionArgs) {
        int count;
        switch (URI_MATCHER.match(uri)) {
            case CODIGO_URI_TODOS:
                count = banco.delete(BANCO_TABELA, selection, selectionArgs);
                Log.i(TAG, "Registros deletados: " + count);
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

        long id = banco.insert(BANCO_TABELA, null, values);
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
        Context context = getContext();
        BancoHelper helper = new BancoHelper(context);
        banco = helper.getWritableDatabase();
        if (banco != null) {
            Log.i(TAG, "Provedor criado com sucesso");
            return true;
        }
        return false;
    }

    @Nullable
    @Override
    public Cursor query(@NonNull Uri uri, @Nullable String[] projection,
                        @Nullable String selection, @Nullable String[] selectionArgs,
                        @Nullable String sortOrder) {
        SQLiteQueryBuilder sqb = new SQLiteQueryBuilder();
        sqb.setTables(BANCO_TABELA);

        Cursor cursor = sqb.query(banco, projection, selection, selectionArgs,
                null, null, sortOrder);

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
                count = banco.update(BANCO_TABELA, values, selection, selectionArgs);
                Log.i(TAG, "Registros alterados: " + count);
                break;
            default:
                throw new IllegalArgumentException("URI inválida para update: " + uri);
        }
        getContext().getContentResolver().notifyChange(uri, null);
        return count;
    }
}//class
