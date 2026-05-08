package com.pdm2.prova2treino1.ui.personagem;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;

import com.pdm2.prova2treino1.SharedViewModel;
import com.pdm2.prova2treino1.adapter.PersonagemAdapter;
import com.pdm2.prova2treino1.databinding.FragmentPersonagemBinding;

public class PersonagemFragment extends Fragment {
    private FragmentPersonagemBinding binding;
    private PersonagemAdapter adapter;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentPersonagemBinding.inflate(inflater, container, false);
        SharedViewModel sharedViewModel =
                new ViewModelProvider(requireActivity()).get(SharedViewModel.class);


        adapter = new PersonagemAdapter(getContext(), null);

        sharedViewModel.carregarDados();

        sharedViewModel.getLista().observe(getViewLifecycleOwner(), itens -> {
            if(itens != null) {
                adapter.atualizarLista(itens);
            }
        });

        binding.recyclerviewPersonagem.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.recyclerviewPersonagem.addItemDecoration(new SpaceItemDecoration(16));
        binding.recyclerviewPersonagem.setAdapter(adapter);
        return binding.getRoot();
    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}