package com.prova2.ulissesdasilvabembem.ui.jogo;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.NumberPicker;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import com.prova2.ulissesdasilvabembem.R;
import com.prova2.ulissesdasilvabembem.model.Usuario;
import com.prova2.ulissesdasilvabembem.ui.home.HomeViewModel;

public class JogoFragment extends Fragment {
    private EditText etNome;
    private NumberPicker numberPicker1, numberPicker2;
    private Button btjogar;
    private JogoViewModel jogoViewModel;
    private HomeViewModel homeViewModel;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_jogo, container, false);

        jogoViewModel = new ViewModelProvider(this).get(JogoViewModel.class);
        homeViewModel = new ViewModelProvider(requireActivity()).get(HomeViewModel.class);
        etNome = root.findViewById(R.id.etNome);
        numberPicker1 = root.findViewById(R.id.numberPicker);
        numberPicker2 = root.findViewById(R.id.numberPicker2);
        btjogar = root.findViewById(R.id.btJogar);

        homeViewModel.getPersonagens().observe(getViewLifecycleOwner(), lista -> {
            if (lista != null) {
                numberPicker1.setMinValue(1);
                numberPicker1.setMaxValue(lista.size());
                numberPicker2.setMinValue(1);
                numberPicker2.setMaxValue(lista.size());
            }
        });

        btjogar.setOnClickListener(v -> {
            int valor1 = numberPicker1.getValue();
            int valor2 = numberPicker2.getValue();

            jogoViewModel.prepararSublistaJogo(homeViewModel.getPersonagens().getValue(), valor1, valor2);
            String nome = etNome.toString();
            Usuario usuario = new Usuario(nome);
            usuario.setId(1);
            Log.d("TAG", "nome do usuario" + usuario.getName());
            jogoViewModel.salvarUsuario(usuario);
            Navigation.findNavController(v).navigate(R.id.nav_resultado);
        });

        return root;
    }
}

