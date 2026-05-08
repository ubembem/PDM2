package com.prova2.ulissesdasilvabembem.ui.newList;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.NumberPicker;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import com.prova2.ulissesdasilvabembem.R;
import com.prova2.ulissesdasilvabembem.ui.home.HomeViewModel;
import com.prova2.ulissesdasilvabembem.viewModel.ViewModel;

public class NewListFragment extends Fragment {
    private NewListViewModel newListViewModel;
    private ViewModel sharedViewModel;
    private HomeViewModel homeViewModel;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_new_list, container, false);

        newListViewModel = new ViewModelProvider(this).get(NewListViewModel.class);
        sharedViewModel = new ViewModelProvider(requireActivity()).get(ViewModel.class);
        homeViewModel = new ViewModelProvider(requireActivity()).get(HomeViewModel.class);

        NumberPicker picker = root.findViewById(R.id.numberPicker);
        Button btn = root.findViewById(R.id.btJogar);

        homeViewModel.getPersonagens().observe(getViewLifecycleOwner(), lista -> {
            if (lista != null) {
                picker.setMinValue(1);
                picker.setMaxValue(lista.size());
            }
        });

        btn.setOnClickListener(v -> {
            int qtd = picker.getValue();
            int totalDisponivel = (homeViewModel.getPersonagens().getValue() != null) ?
                    homeViewModel.getPersonagens().getValue().size() : 0;

            if (newListViewModel.validarQuantidade(qtd, totalDisponivel)) {
                sharedViewModel.prepararSublista(homeViewModel.getPersonagens().getValue(), qtd);

                Navigation.findNavController(v).navigate(R.id.nav_sublista);
            }
        });

        newListViewModel.getErroValidacao().observe(getViewLifecycleOwner(), erro -> {
            Toast.makeText(getContext(), erro, Toast.LENGTH_SHORT).show();
        });

        return root;
    }
}