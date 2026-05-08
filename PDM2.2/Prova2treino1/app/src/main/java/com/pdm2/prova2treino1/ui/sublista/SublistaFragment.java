package com.pdm2.prova2treino1.ui.sublista;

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
import com.pdm2.prova2treino1.adapter.PersonagemAdapter;
import com.pdm2.prova2treino1.databinding.FragmentPersonagemBinding;
import com.pdm2.prova2treino1.databinding.FragmentSublistaBinding;
import com.pdm2.prova2treino1.ui.personagem.SpaceItemDecoration;

import java.util.Objects;

public class SublistaFragment extends Fragment {
    private FragmentSublistaBinding binding;
    private PersonagemAdapter adapter;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        binding = FragmentSublistaBinding.inflate(inflater, container, false);
        SharedViewModel sharedViewModel =
                new ViewModelProvider(requireActivity()).get(SharedViewModel.class);

        adapter = new PersonagemAdapter(getContext(), null);
        binding.recyclerviewSublista.setAdapter(adapter);
        binding.recyclerviewSublista.setLayoutManager(new GridLayoutManager(getContext(), 3));
        binding.recyclerviewSublista.addItemDecoration(new SpaceItemDecoration(16));

        binding.btGerar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int quantidade = 0;
                if(binding.etQuantidade.getText().toString().isEmpty()){
                    Toast.makeText(getContext(), "Digite um valor!", Toast.LENGTH_SHORT).show();
                }else{
                    quantidade = Integer.parseInt(binding.etQuantidade.getText().toString());
                    if(quantidade > 0 && quantidade <= Objects.requireNonNull(sharedViewModel.getLista().getValue()).size()){
                        sharedViewModel.gerarSubLista(quantidade, sharedViewModel.getLista().getValue());
                    }else{
                        Toast.makeText(getContext(), "Digite um valor válido entre 0 e " + Objects.requireNonNull(sharedViewModel.getLista().getValue()).size(), Toast.LENGTH_SHORT).show();
                    }

                }
            }
        });

        sharedViewModel.getSublista().observe(getViewLifecycleOwner(), itens -> {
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