package com.example.ulissesdasilvabembem.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ulissesdasilvabembem.MainActivity;
import com.example.ulissesdasilvabembem.R;
import com.example.ulissesdasilvabembem.SharedViewModel;
import com.example.ulissesdasilvabembem.adapter.AlunoAdapter;
import com.example.ulissesdasilvabembem.databinding.FragmentListaGeralBinding;
import com.example.ulissesdasilvabembem.model.Aluno;

import java.util.ArrayList;
import java.util.List;

public class ListaGeralFragment extends Fragment {
    private AlunoAdapter adapter;
    private FragmentListaGeralBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        SharedViewModel sharedViewModel =
                new ViewModelProvider(this).get(SharedViewModel.class);

        binding = FragmentListaGeralBinding.inflate(inflater, container, false);
        View root = binding.getRoot();
        adapter = new AlunoAdapter(new ArrayList<>());
        binding.listViewDados.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.listViewDados.setAdapter(adapter);

        sharedViewModel.carregarDados();

        sharedViewModel.getAlunosLiveData().observe(getViewLifecycleOwner(), new Observer<List<Aluno>>() {
            @Override
            public void onChanged(List<Aluno> alunos) {
                if (alunos != null) {
                    adapter.setAlunos(alunos);
                    adapter.notifyDataSetChanged();
                }else{
                    binding.tvMensagem.setText(R.string.sem_retorno);
                    binding.tvMensagem.setVisibility(View.VISIBLE);
                }
            }
        });

        sharedViewModel.getMensagem().observe(getViewLifecycleOwner(), mensagem -> {
            if (mensagem != null && !mensagem.isEmpty()) {
                binding.tvMensagem.setText(mensagem);
                binding.tvMensagem.setVisibility(View.VISIBLE);
            }
        });

        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}