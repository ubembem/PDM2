package com.pdm2.trabalho6.view;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.pdm2.trabalho6.databinding.ActivityMaiorMenorIdadeBinding;

public class MaiorMenorIdadeActivity extends AppCompatActivity {
    private ActivityMaiorMenorIdadeBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMaiorMenorIdadeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        binding.setLifecycleOwner(this);
//Professora eu tinha criado o viewModel para cada activity como no comentário, porém como não alterei
// os dados, acaba que fica desnecessário usá-lo. Caso o correto fosse mesmo assim receber os dados e
// setar na variavel viewModel me avise. Também não passei o Aluno completo para não ter que usar o parcelable

//O da média não apaguei ainda vou deixar assim só para a senhora entender o que eu disse,
// que depois que fiz que vi que não tinha necessidade

        String nomeMaisNova = getIntent().getStringExtra("nomeMaisNova");
        String nomeMaisVelha = getIntent().getStringExtra("nomeMaisVelha");
        String idadeMaisNova = getIntent().getStringExtra("idadeMaisNova");
        String idadeMaisVelha = getIntent().getStringExtra("idadeMaisVelha");

        if (nomeMaisNova != null && nomeMaisVelha != null && idadeMaisNova != null && idadeMaisVelha != null) {
            binding.setNomeMaisNova(nomeMaisNova);
            binding.setNomeMaisVelha(nomeMaisVelha);
            binding.setIdadeMaisNova(idadeMaisNova);
            binding.setIdadeMaisVelha(idadeMaisVelha);
        }
    }
}