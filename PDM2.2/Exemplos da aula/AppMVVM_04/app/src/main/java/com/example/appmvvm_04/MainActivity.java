package com.example.appmvvm_04;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.appmvvm_04.databinding.ActivityMainBinding;

import java.util.List;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private AlunoAdapter adapter;
    private AlunoViewModel viewModel;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //setContentView(R.layout.activity_main);
        binding = DataBindingUtil.setContentView(this,R.layout.activity_main);
        viewModel = new ViewModelProvider(this).get(AlunoViewModel.class);
        binding.setVm(viewModel);
        binding.setLifecycleOwner(this);

        adapter = new AlunoAdapter();
        binding.listViewAlunos.setLayoutManager(new LinearLayoutManager(this));
        binding.listViewAlunos.setAdapter(adapter);

        viewModel.getListaAlunos().observe(this, new Observer<List<Aluno>>() {
            @Override
            public void onChanged(List<Aluno> alunos) {
                if(alunos != null){
                    adapter.substituirLista(alunos);
                }
            }
        });


    }
}