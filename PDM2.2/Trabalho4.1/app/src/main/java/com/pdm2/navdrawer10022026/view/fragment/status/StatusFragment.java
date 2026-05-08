package com.pdm2.navdrawer10022026.view.fragment.status;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.pdm2.navdrawer10022026.adapter.StatusAdapter;
import com.pdm2.navdrawer10022026.viewModel.SharedViewModel;
import com.pdm2.navdrawer10022026.databinding.FragmentStatusBinding;

public class StatusFragment extends Fragment {

    private FragmentStatusBinding binding;
    private StatusAdapter adapter;
    private SharedViewModel viewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentStatusBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        adapter = new StatusAdapter();
        binding.recyclerViewStatus.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.recyclerViewStatus.setAdapter(adapter);

        viewModel = new ViewModelProvider(requireActivity()).get(SharedViewModel.class);

        viewModel.getListaAlunos().observe(getViewLifecycleOwner(), students -> {
            if (students != null) {
                adapter.substituirLista(students);
            }
        });
    }
}