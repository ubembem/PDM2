package com.pdm2.prova2treino1.ui.jogo;

import android.app.Notification;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;

import com.pdm2.prova2treino1.SharedViewModel;
import com.pdm2.prova2treino1.adapter.PersonagemJogoAdapter;
import com.pdm2.prova2treino1.databinding.FragmentJogoBinding;

import java.util.Objects;

public class JogoFragment extends Fragment {
    private FragmentJogoBinding binding;
    private PersonagemJogoAdapter adapter;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        binding = FragmentJogoBinding.inflate(inflater, container, false);
        SharedViewModel sharedViewModel =
                new ViewModelProvider(requireActivity()).get(SharedViewModel.class);

        adapter = new PersonagemJogoAdapter(getContext(), null);
        binding.recyclerviewJogo.setAdapter(adapter);
        binding.recyclerviewJogo.setLayoutManager(new GridLayoutManager(getContext(), 2));

        binding.btJogar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int personagem1, personagem2;
                if(binding.editTextPersonagem1.getText().toString().isEmpty() || binding.editTextPersonagem2.getText().toString().isEmpty()){
                    Toast.makeText(getContext(), "Digite um valor para os dois personagens!", Toast.LENGTH_SHORT).show();
                }else{
                    personagem1 = Integer.parseInt(binding.editTextPersonagem1.getText().toString());
                    personagem2 = Integer.parseInt(binding.editTextPersonagem2.getText().toString());
                    if(personagem1 > 0 && personagem1 <= Objects.requireNonNull(sharedViewModel.getLista().getValue()).size() && personagem2 > 0 && personagem2 <= Objects.requireNonNull(sharedViewModel.getLista().getValue()).size()){
                        sharedViewModel.gerarSubListaJogo(personagem1, personagem2);
                    }else{
                        Toast.makeText(getContext(), "Digite um valor válido entre 0 e " + Objects.requireNonNull(sharedViewModel.getLista().getValue()).size(), Toast.LENGTH_SHORT).show();
                    }

                }
            }
        });

        sharedViewModel.getSublistaJogo().observe(getViewLifecycleOwner(), itens -> {
            if(itens != null) {
                adapter.atualizarLista(itens);
            }
        });


        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
