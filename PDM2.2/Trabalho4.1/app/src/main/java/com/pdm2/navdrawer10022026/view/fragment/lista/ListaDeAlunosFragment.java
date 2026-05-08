package com.pdm2.navdrawer10022026.view.fragment.lista;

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
import com.pdm2.navdrawer10022026.adapter.StudentAdapter;
import com.pdm2.navdrawer10022026.databinding.FragmentListaAlunosBinding;
import com.pdm2.navdrawer10022026.viewModel.SharedViewModel;   // ← Import corrigido

public class ListaDeAlunosFragment extends Fragment {
    private FragmentListaAlunosBinding binding;
    private StudentAdapter adapter;
    private SharedViewModel viewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentListaAlunosBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        adapter = new StudentAdapter();
        binding.recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.recyclerView.setAdapter(adapter);

        viewModel = new ViewModelProvider(requireActivity()).get(SharedViewModel.class);

        viewModel.getListaAlunos().observe(getViewLifecycleOwner(), students -> {
            if (students != null) {
                adapter.substituirLista(students);
            }
        });

        viewModel.getMensagemErro().observe(getViewLifecycleOwner(), erro -> {
            if (erro != null) {
                Toast.makeText(requireContext(), erro, Toast.LENGTH_LONG).show();
            }
        });

        if (viewModel.getListaAlunos().getValue() == null ||
                viewModel.getListaAlunos().getValue().isEmpty()) {
            viewModel.carregarDados();
        }
    }
}