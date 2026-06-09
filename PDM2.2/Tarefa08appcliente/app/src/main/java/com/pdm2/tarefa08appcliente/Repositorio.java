package com.pdm2.tarefa08appcliente;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;

import java.util.ArrayList;
import java.util.List;

public class Repositorio {
    private ContentResolver contentResolver;
    public static final String AUTHORITY = "com.pdm2.tarefa08appprovedor";
    public static final String PATH = "dados";

    public static final Uri CONTENT_URI =
            Uri.parse("content://" + AUTHORITY + "/" + PATH);
    public Repositorio(Context context) {
        contentResolver = context.getContentResolver();
    }

    public void adicionarContato(Contato contato) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("nome", contato.getNome());
        contentValues.put("telefone", contato.getTelefone());
        contentResolver.insert(CONTENT_URI, contentValues);
    }

    public List<Contato> getListaDeContatos() {
        List<Contato> lista = new ArrayList<>();
        Cursor cursor = contentResolver.query(CONTENT_URI, null, null, null, null);
        if(cursor != null){
            while(cursor.moveToNext()){
                Contato contato = new Contato();
                contato.set_id(cursor.getLong(0));
                contato.setNome(cursor.getString(1));
                contato.setTelefone(cursor.getString(2));
                lista.add(contato);
            }
            cursor.close();
        }
        return lista;
    }

    public void removerContato(Contato contato) {
        Uri uri = Uri.parse(CONTENT_URI + "/" + contato.get_id());
        contentResolver.delete(uri, null, null);
    }

    public void atualizarContato(Contato contato) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("nome", contato.getNome());
        contentValues.put("telefone", contato.getTelefone());
        Uri uri = Uri.parse(CONTENT_URI + "/" + contato.get_id());
        contentResolver.update(uri, contentValues, null, null);
    }

    public Contato getContato(int indice) {
        Contato contato = new Contato();
        Cursor cursor = contentResolver.query(CONTENT_URI, null, null, null, null);
        if(cursor != null){
            cursor.moveToPosition(indice);
            contato.set_id(cursor.getLong(0));
            contato.setNome(cursor.getString(1));
            contato.setTelefone(cursor.getString(2));
            cursor.close();
            return contato;
        }
        return contato;
    }
}
