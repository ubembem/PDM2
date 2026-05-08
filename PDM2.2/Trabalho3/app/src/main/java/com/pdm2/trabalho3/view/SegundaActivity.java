package com.pdm2.trabalho3.view;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.pdm2.trabalho3.adapter.StatusAdapter;
import com.pdm2.trabalho3.databinding.SegundaActivityBinding;
import com.pdm2.trabalho3.model.Student;
import com.pdm2.trabalho3.viewModel.SegundaTelaViewModel;
import java.util.ArrayList;

public class SegundaActivity extends AppCompatActivity {
    private SegundaActivityBinding binding;
    private StatusAdapter adapter;
    private SegundaTelaViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = SegundaActivityBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        viewModel = new ViewModelProvider(this).get(SegundaTelaViewModel.class);

        adapter = new StatusAdapter();
        binding.recyclerViewStatus.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerViewStatus.setAdapter(adapter);

        ArrayList<Student> estudantes = getIntent().getParcelableArrayListExtra("LISTA_ESTUDANTES", Student.class);

        if (estudantes != null && !estudantes.isEmpty()) {
            viewModel.receberDadosDaTelaAnterior(estudantes);
        } else {
            Toast.makeText(this, "Nenhum dado recebido", Toast.LENGTH_SHORT).show();
        }

        viewModel.getLista().observe(this, students -> {
            if (students != null) {
                adapter.substituirLista(students);
            }
        });

        viewModel.getMediaTurma().observe(this, media -> {
            if (media != null) {
                binding.textMediaTurma.setText("Média geral da turma: " + String.format("%.2f", media));
            }
        });

        viewModel.getMensagem().observe(this, erro -> {
            if (erro != null) {
                Toast.makeText(this, erro, Toast.LENGTH_LONG).show();
            }
        });
    }
}
