package com.pdm2.trabalho3.view;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.pdm2.trabalho3.R;
import com.pdm2.trabalho3.adapter.StudentAdapter;
import com.pdm2.trabalho3.databinding.ActivityMainBinding;
import com.pdm2.trabalho3.model.Student;
import com.pdm2.trabalho3.viewModel.MainViewModel;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private StudentAdapter adapter;
    private MainViewModel viewModel;
    private Button btResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        adapter = new StudentAdapter();
        binding.recyclerView.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerView.setAdapter(adapter);

        btResultado = binding.btResultado;

        viewModel = new ViewModelProvider(this).get(MainViewModel.class);

        viewModel.getLista().observe(this, new Observer<List<Student>>() {
            @Override
            public void onChanged(List<Student> estudantes) {
                if(estudantes != null){
                    adapter.substituirLista(estudantes);
                }
            }
        });

        viewModel.getMensagem().observe(this, new Observer<String>() {
            @Override
            public void onChanged(String error) {
                if (error != null) {
                    Toast.makeText(MainActivity.this,
                                    error,
                                    Toast.LENGTH_LONG)
                            .show();
                }
            }
        });

        viewModel.carregarDados();

        binding.btResultado.setOnClickListener(v -> {
            List<Student> estudantes = viewModel.getLista().getValue();

            if (estudantes == null || estudantes.isEmpty()) {
                Toast.makeText(this, "Dados ainda não carregados", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(MainActivity.this, SegundaActivity.class);
            intent.putParcelableArrayListExtra("LISTA_ESTUDANTES", new ArrayList<>(estudantes));
            startActivity(intent);
        });
    }
}