package com.pdm2.trabalho10app.presentation.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.pdm2.trabalho10app.databinding.FragmentResumo3Binding;
import com.pdm2.trabalho10app.presentation.viewModel.VideoViewModel;

public class Resumo3Fragment extends Fragment {

    private FragmentResumo3Binding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentResumo3Binding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        VideoViewModel videoViewModel = new ViewModelProvider(requireActivity()).get(VideoViewModel.class);

        videoViewModel.getListaVideosLiveData().observe(getViewLifecycleOwner(), listaDeVideos -> {
            if (listaDeVideos != null && listaDeVideos.size() > 2) {
                binding.setResumo(listaDeVideos.get(2).getResumo());
                binding.setTitulo(listaDeVideos.get(2).getTitulo());

                binding.executePendingBindings();
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
