package com.pdm2.clienteprovider;

import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private ListView lista;
    private SimpleCursorAdapter adapter;

    public static final String AUTHORITY = "com.example.dadosprovider_05052026";
    public static final String PATH = "dados";
    public static final Uri CONTENT_URI =
            Uri.parse("content://" + AUTHORITY + "/" + PATH);
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Button btnMostrar = findViewById(R.id.btnMostrar);
        lista = findViewById(R.id.lista);

        String[] colunas = new String[]{"nome", "telefone"};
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

        btnMostrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                atualizarLista();
            }
        });

    }//onCReate

    private void atualizarLista() {
        Cursor cursor = getContentResolver().query(
                CONTENT_URI,
                null,
                null,
                null,
                null
        );
        adapter.changeCursor(cursor);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (adapter != null && adapter.getCursor() != null) {
            adapter.getCursor().close();
        }
    }

}//class

