package com.pdm2.appclienteprovidertreinamento;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import androidx.appcompat.app.AppCompatActivity;
import com.pdm2.appclienteprovidertreinamento.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private ArrayAdapter<Contato> adapter;
    private MainViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        viewModel = new MainViewModel(getApplication());
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_2);

        binding.rvListaContatos.setAdapter(adapter);
        viewModel.getContatos().observe(this, contatos -> {
            adapter.clear();
            adapter.addAll(contatos);
            adapter.notifyDataSetChanged();
        });
        binding.btnAdicionar.setOnClickListener(v -> {
            String nome = "Contato";
            String telefone = "98787238472";
            if (!nome.isEmpty() && !telefone.isEmpty()) {
                viewModel.adicionarContato(new Contato(nome, telefone));
            }
        });
        binding.btnMostrar.setOnClickListener(v -> {
            viewModel.listarContatos();
        });

    }//onCreate

}//class