package com.pdm2.trabalho14parte1.data.local.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.pdm2.trabalho14parte1.data.local.entity.Pessoa;

import java.util.List;

public class BancoHelper extends SQLiteOpenHelper {
    private static final int BANCO_VERSAO = 1;
    private static final String BANCO_NOME = "meu_banco.db";
    public static final String BANCO_TABELA = "pessoa";
    public static final String ID = "_id";
    public static final String NOME = "nome";
    public static final String ANO_NASC = "ano_nasc";
    public static final String ALTURA = "alturaREAL";
    public static final String PESO = "pesoREAL";
    private static final String CRIA_TABELA =
            "CREATE TABLE " + BANCO_TABELA + " (" +
                    ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    NOME + " TEXT, " +
                    ANO_NASC + " INTEGER, "+
                    ALTURA + "REAL , " +
                    PESO + "REAL )";
    private static final String DELETA_TABELA =
            "DROP TABLE IF EXISTS " + BANCO_TABELA;
    public BancoHelper(Context context) {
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

    public void addListaInicial(List<Pessoa> pessoaList){
        SQLiteDatabase db = this.getWritableDatabase();

        //Deixei essa linha para limpar o banco, depois mudar a lógica para verificar se os dados já foram inseridos
        //Também pensei em uma lógica para ver se o registro já existe, mas pode ter pessoas com o mesmo nome.
        db.delete(BANCO_TABELA, null, null);
        if(pessoaList != null){
            for (Pessoa p : pessoaList ) {
                ContentValues valores = new ContentValues();
                valores.put(NOME, p.getNome());
                valores.put(ANO_NASC, p.getAnoNascimento());
                valores.put(ALTURA, p.getAltura());
                valores.put(PESO, p.getPeso());

                db.insert(BANCO_TABELA, null, valores);
            }
        }
    }
}
