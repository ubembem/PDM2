package com.example.appgsonhttp_01;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private Repositorio repositorio;
    private ListView listView;
    private ArrayAdapter<String> adapter;
    private List<String> lista;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        listView = findViewById(R.id.listViewDados);
        lista = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1,lista);
        listView.setAdapter(adapter);
        repositorio = new Repositorio();
        carregarDados();
    }

    private void carregarDados() {
        Toast.makeText(this, "download ....", Toast.LENGTH_SHORT).show();
        repositorio.obterDados(new Repositorio.Callback(){
            @Override
            public void sucesso(List<String> itens) {
                lista.clear();
                lista.addAll(itens);
                adapter.notifyDataSetChanged();
                Toast.makeText(MainActivity.this, "dados carregados", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void erro(String mensagem) {
                Toast.makeText(MainActivity.this, mensagem, Toast.LENGTH_SHORT).show();
            }
        });
    }
}