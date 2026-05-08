package com.pdm2.trabalho6.view;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.pdm2.trabalho6.databinding.ActivityMediaImcBinding;
import com.pdm2.trabalho6.viewModel.MediaViewModel;

import androidx.lifecycle.ViewModelProvider;

public class MediaIMCActivity extends AppCompatActivity {
    private ActivityMediaImcBinding binding;
    private MediaViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMediaImcBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        binding.setLifecycleOwner(this);
        viewModel = new ViewModelProvider(this).get(MediaViewModel.class);

        String media = getIntent().getStringExtra("mediaIMC");
        if (media != null) {
            viewModel.setMediaIMC(media);
        }else{
            viewModel.setMensagemErro("Erro ao carregar média");
        }

        viewModel.getMediaIMC().observe(this, mediaIMC -> {
            binding.setMedia(mediaIMC);
        });
//Professora eu tinha criado o viewModel para cada activity como no comentário, porém como não alterei
// os dados, acaba que fica desnecessário usá-lo. Caso o correto fosse mesmo assim receber os dados e
// setar na variavel viewModel me avise. Também não passei o Aluno completo para não ter que usar o parcelable

//O da média não apaguei ainda vou deixar assim só para a senhora entender o que eu disse,
// que depois que fiz que vi que não tinha necessidade

    }
}