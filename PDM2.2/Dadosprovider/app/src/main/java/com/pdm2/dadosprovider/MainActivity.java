package com.pdm2.dadosprovider;


import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = MainActivity.class.getSimpleName();
    private ListView lista;
    private SimpleCursorAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Button btnAdicionar = findViewById(R.id.btnAdicionar);
        Button btnMostrar = findViewById(R.id.btnMostrar);
        lista = findViewById(R.id.lista);

        String[] colunas = new String[]{DadosProvider.NOME,
                DadosProvider.TELEFONE};
        int[] views = new int[]{android.R.id.text1, android.R.id.text2};
        adapter = new SimpleCursorAdapter(
                this,
                android.R.layout.simple_list_item_2,
                null,
                colunas,
                views,
                0
        );
        lista.setAdapter(adapter);

        btnAdicionar.setOnClickListener(v -> {
            inserir();
        });

        btnMostrar.setOnClickListener(v -> {
            atualizar();
        });
    }//onCreate

    private void atualizar() {
        Cursor cursor = getContentResolver().query(
                DadosProvider.CONTENT_URI,
                null,
                null,
                null,
                null
        );
        adapter.changeCursor(cursor);
    }//

    private void inserir() {
        ContentValues values = new ContentValues();
        values.put(DadosProvider.NOME, "Contato " +
                new Random().nextInt(100));
        values.put(DadosProvider.TELEFONE, "9999-" +
                new Random().nextInt(9999));

        Uri uri = getContentResolver().insert(DadosProvider.CONTENT_URI,
                values);
        Log.i(TAG, "Inserido em: " + uri);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (adapter != null && adapter.getCursor() != null) {
            adapter.getCursor().close();
        }
    }//


}//class