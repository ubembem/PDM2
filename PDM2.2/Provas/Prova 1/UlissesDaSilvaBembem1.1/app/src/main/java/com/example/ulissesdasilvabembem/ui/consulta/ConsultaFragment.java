package com.example.ulissesdasilvabembem.ui.consulta;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.ulissesdasilvabembem.SharedViewModel;
import com.example.ulissesdasilvabembem.databinding.FragmentConsultarPorNumberBinding;
import com.example.ulissesdasilvabembem.model.Aluno;

public class ConsultaFragment extends Fragment {
    private FragmentConsultarPorNumberBinding binding;
    private SharedViewModel sharedViewModel;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        sharedViewModel = new ViewModelProvider(this).get(SharedViewModel.class);
        binding = FragmentConsultarPorNumberBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        binding.buttonCalcular.setOnClickListener(v -> {
            String textoNumero = binding.editTextNumero.getText().toString().trim();

            if (textoNumero.isEmpty()) {
                Toast.makeText(getContext(), "Digite um número entre 1 e 6", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                int numero = Integer.parseInt(textoNumero);

                if (numero < 1 || numero > 6) {
                    Toast.makeText(getContext(), "Número deve estar entre 1 e 6", Toast.LENGTH_SHORT).show();
                    return;
                }

                sharedViewModel.consultarPorNumero(numero);

            } catch (NumberFormatException e) {
                Toast.makeText(getContext(), "Digite apenas números", Toast.LENGTH_SHORT).show();
            }
        });

        sharedViewModel.getAlunoSelecionado().observe(getViewLifecycleOwner(), aluno -> {
            if (aluno != null) {
                exibirDadosDoAluno(aluno);
            } else {
                limparCampos();
                Toast.makeText(getContext(), "Aluno não encontrado", Toast.LENGTH_SHORT).show();
            }
        });

        sharedViewModel.getPercentualAcerto().observe(getViewLifecycleOwner(), percentual -> {
            if (percentual != null) {
                binding.setPercentualAcerto(String.valueOf(percentual.intValue()));
            }
        });

        return root;
    }

    private void exibirDadosDoAluno(Aluno aluno) {
        binding.llResposta.setVisibility(View.VISIBLE);
        binding.setAluno(aluno);
    }

    private void limparCampos() {
        binding.setAluno(null);
        binding.llResposta.setVisibility(View.GONE);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}