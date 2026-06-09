package com.pdm2.trabalho10app.presentation.fragment;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.pdm2.trabalho10app.presentation.viewModel.VideoViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.pdm2.trabalho10app.databinding.FragmentResumo1Binding;

public class Resumo1Fragment extends Fragment {
    private FragmentResumo1Binding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentResumo1Binding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated (@NonNull View view, @Nullable Bundle savedInstanceState){
        super.onViewCreated(view, savedInstanceState);

        VideoViewModel videoViewModel = new ViewModelProvider(requireActivity()).get(VideoViewModel.class);

        videoViewModel.getListaVideosLiveData().observe(getViewLifecycleOwner(), listaDeVideos -> {
            if (listaDeVideos != null && listaDeVideos.size() > 2) {
                binding.setTitulo(listaDeVideos.get(0).getTitulo());
                binding.setResumo(listaDeVideos.get(0).getResumo());

                binding.executePendingBindings();
            }
        });

//        videoViewModel.getVideoLiveData(0).observe(getViewLifecycleOwner(), video ->{
//            if(video != null){
//                binding.setTitulo(video.getTitulo());
//                binding.setResumo(video.getResumo());
//            }
//        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
        Log.i("CakeFragment","onDestroyView");
    }
}
