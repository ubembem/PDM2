package com.pdm2.trabalho6.view.fragment.lista;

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
import com.pdm2.trabalho6.adapter.PessoaBaixadaAdapter;
import com.pdm2.trabalho6.databinding.FragmentPessasBinding;
import com.pdm2.trabalho6.helper.NotificationHelper;
import com.pdm2.trabalho6.viewModel.SharedViewModel;

public class ListaDePessoasFragment extends Fragment {
    private FragmentPessasBinding binding;
    private PessoaBaixadaAdapter adapter;
    private SharedViewModel viewModel;
    private boolean notificacaoJaExibida = false;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentPessasBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        adapter = new PessoaBaixadaAdapter();
        binding.recyclerViewPessoasBaixadas.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.recyclerViewPessoasBaixadas.setAdapter(adapter);

        viewModel = new ViewModelProvider(requireActivity()).get(SharedViewModel.class);

        viewModel.getListaPessoas().observe(getViewLifecycleOwner(), pessoas -> {
            if (pessoas != null) {
                adapter.substituirLista(pessoas);

                if (!notificacaoJaExibida && !pessoas.isEmpty()) {
                    NotificationHelper.mostrarNotificacao(
                            requireContext()
                    );
                    notificacaoJaExibida = true;
                }
            }
        });

        viewModel.getMensagemErro().observe(getViewLifecycleOwner(), erro -> {
            if (erro != null) {
                Toast.makeText(requireContext(), erro, Toast.LENGTH_LONG).show();
            }
        });

        if (viewModel.getListaPessoas().getValue() == null ||
                viewModel.getListaPessoas().getValue().isEmpty()) {
            viewModel.carregarDados();
        }
    }
}