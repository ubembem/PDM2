package com.pdm2.trabalho6.view.fragment.media;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.pdm2.trabalho6.adapter.PessoaAdapter;
import com.pdm2.trabalho6.databinding.FragmentNomeIdadeBinding;
import com.pdm2.trabalho6.viewModel.SharedViewModel;

public class NomesIdadesFragment extends Fragment {
    private FragmentNomeIdadeBinding binding;
    private SharedViewModel viewModel;
    private PessoaAdapter adapter;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentNomeIdadeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        adapter = new PessoaAdapter();
        binding.recyclerViewPessoasIdade.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.recyclerViewPessoasIdade.setAdapter(adapter);
        viewModel = new ViewModelProvider(requireActivity()).get(SharedViewModel.class);

        viewModel.getListaPessoas().observe(getViewLifecycleOwner(), pessoas -> {
            if (pessoas != null) {
                adapter.substituirLista(pessoas);
            }
        });

        viewModel.getMensagemErro().observe(getViewLifecycleOwner(), erro -> {
            if (erro != null) Toast.makeText(requireContext(), erro, Toast.LENGTH_SHORT).show();
        });
    }
}