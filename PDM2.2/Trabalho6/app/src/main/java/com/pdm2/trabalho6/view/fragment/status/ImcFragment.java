package com.pdm2.trabalho6.view.fragment.status;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.pdm2.trabalho6.adapter.IMCAdapter;
import com.pdm2.trabalho6.databinding.FragmentImcListBinding;
import com.pdm2.trabalho6.viewModel.SharedViewModel;

public class ImcFragment extends Fragment {
    private FragmentImcListBinding binding;
    private IMCAdapter adapter;
    private SharedViewModel viewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentImcListBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        adapter = new IMCAdapter();
        binding.recyclerViewIMC.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.recyclerViewIMC.setAdapter(adapter);

        viewModel = new ViewModelProvider(requireActivity()).get(SharedViewModel.class);

        viewModel.getListaPessoas().observe(getViewLifecycleOwner(), pessoas -> {
            if (pessoas != null) {
                adapter.substituirLista(pessoas);
            }
        });
    }
}