package com.pdm2.prova1treino.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.fragment.NavHostFragment;

import com.pdm2.prova1treino.R;
import com.pdm2.prova1treino.adapter.AlunoAdapter;
import com.pdm2.prova1treino.databinding.FragmentListaGeralBinding;
import com.pdm2.prova1treino.model.Aluno;
import com.pdm2.prova1treino.viewModel.MainViewModel;

import java.util.ArrayList;
import java.util.List;

public class ListaFragment extends Fragment {
    private AlunoAdapter adapter;
    private List<Aluno> lista = new ArrayList<>();
    private FragmentListaGeralBinding binding;
    private MainViewModel viewModel;

    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState
    ) {

        binding = FragmentListaGeralBinding.inflate(inflater, container, false);
        return binding.getRoot();

    }

    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new MainViewModel();

//        binding.listviewLista.setOnItemClickListener((parent, view1, position, id) -> {
//            Aluno aluno = (Aluno) parent.getItemAtPosition(position);
//        });

        viewModel.carregarDadosDoRepositorio();

        viewModel.getListaAlunos().observe(getViewLifecycleOwner(), listaAlunos -> {
            if (listaAlunos != null && !listaAlunos.isEmpty()) {
                lista.clear();
                lista.addAll(listaAlunos);

                if (adapter == null) {
                    adapter = new AlunoAdapter(requireContext(), lista);
                    binding.listviewLista.setAdapter(adapter);
                } else {
                    adapter.notifyDataSetChanged();
                }
            }
        });

        viewModel.getMensagemErro().observe(getViewLifecycleOwner(), mensagem -> {
            Toast.makeText(getContext(), mensagem, Toast.LENGTH_SHORT).show();
        });

    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

}