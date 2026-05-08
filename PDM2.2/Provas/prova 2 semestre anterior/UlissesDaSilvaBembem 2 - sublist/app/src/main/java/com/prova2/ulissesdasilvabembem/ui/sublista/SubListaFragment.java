package com.prova2.ulissesdasilvabembem.ui.sublista;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.prova2.ulissesdasilvabembem.R;
import com.prova2.ulissesdasilvabembem.adapter.PersonagemAdapter;
import com.prova2.ulissesdasilvabembem.viewModel.ViewModel;

public class SubListaFragment extends Fragment {

    private SubListaViewModel sublistaViewModel;
    private ViewModel sharedViewModel;
    private RecyclerView recyclerView;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_sublista, container, false);

        sublistaViewModel = new ViewModelProvider(this).get(SubListaViewModel.class);

        sharedViewModel = new ViewModelProvider(requireActivity()).get(ViewModel.class);

        recyclerView = root.findViewById(R.id.recyclerViewSublista);


        sharedViewModel.getSublistaDePersonagens().observe(getViewLifecycleOwner(), personagens -> {
            if (personagens != null) {
                PersonagemAdapter adapter = new PersonagemAdapter(personagens);
                recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3));
                recyclerView.setAdapter(adapter);
            }
        });

        return root;
    }
}
