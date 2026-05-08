package com.example.imc_aula1mvvm;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.ViewModelProvider;
import com.example.imc_aula1mvvm.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private IMCViewModel viewModel;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_main);
        binding.setVm(viewModel);
        binding.setLifecycleOwner(this);
        viewModel = new ViewModelProvider(this).get(IMCViewModel.class);

        binding.buttonCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double altura = Double.parseDouble(binding.editTextAltura.getText().toString());
                double peso = Double.parseDouble(binding.editTextPeso.getText().toString());

                viewModel.calcular(peso, altura);
            }
        });

        viewModel.getResultado().observe(this, resultado -> {
            binding.textViewResultado.setText(resultado);
        });

    }//onCreate
}//classe