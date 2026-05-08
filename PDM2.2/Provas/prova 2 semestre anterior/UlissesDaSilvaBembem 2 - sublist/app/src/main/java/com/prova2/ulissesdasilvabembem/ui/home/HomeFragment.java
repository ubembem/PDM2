package com.prova2.ulissesdasilvabembem.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import com.prova2.ulissesdasilvabembem.adapter.PersonagemAdapter;
import com.prova2.ulissesdasilvabembem.databinding.FragmentHomeBinding;
import java.util.ArrayList;

public class HomeFragment extends Fragment {
    private FragmentHomeBinding binding;
    private PersonagemAdapter adapter;


    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        HomeViewModel homeViewModel = new ViewModelProvider(this,
                ViewModelProvider.AndroidViewModelFactory.getInstance(requireActivity().getApplication()))
                .get(HomeViewModel.class);

        binding = FragmentHomeBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        adapter = new PersonagemAdapter(new ArrayList<>());
        binding.recyclerViewPersonagens.setLayoutManager(new GridLayoutManager(getContext(), 3));
        binding.recyclerViewPersonagens.setAdapter(adapter);

        homeViewModel.getPersonagens().observe(getViewLifecycleOwner(), personagens -> {
            if (personagens != null && !personagens.isEmpty()) {
                adapter.atualizar(personagens);
            }
        });

        homeViewModel.carregarDadosDoBanco();
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}