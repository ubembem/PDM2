package com.pdm2.aula2;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class ActivityAlunosAprovados extends AppCompatActivity {
    private TextView idadeMedia;
    private ListView aprovados;
    private ArrayAdapter<String> adapter;
    private ArrayList<String> listaDeAprovados = new ArrayList<String>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alunos_aprovados);
        aprovados = findViewById(R.id.alunosAprovados);
        idadeMedia = findViewById(R.id.mediaIdade);

        double media = getIntent().getDoubleExtra("idadeMedia", 0);
        idadeMedia.setText(String.format("Idades média: %.2f", media));
        listaDeAprovados = getIntent().getStringArrayListExtra("alunosAprovados");

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listaDeAprovados);
        aprovados.setAdapter(adapter);
    }//onCreate

}
