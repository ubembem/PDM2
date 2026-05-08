package com.pdm2.navdrawer10022026.view.fragment.media;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import com.pdm2.navdrawer10022026.databinding.FragmentMediaBinding;
import com.pdm2.navdrawer10022026.viewModel.SharedViewModel;

public class MediaFragment extends Fragment {
    private FragmentMediaBinding binding;
    private SharedViewModel viewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentMediaBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        viewModel = new ViewModelProvider(requireActivity()).get(SharedViewModel.class);

        viewModel.getMediaTurma().observe(getViewLifecycleOwner(), media -> {
            if (media != null) {
                binding.textMedia.setText(String.format("Média Geral da Turma: %.2f", media));
            }
        });

        viewModel.getMensagemErro().observe(getViewLifecycleOwner(), erro -> {
            if (erro != null) Toast.makeText(requireContext(), erro, Toast.LENGTH_SHORT).show();
        });
    }
}