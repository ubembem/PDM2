package com.pdm2.trabalho6.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.pdm2.trabalho6.R;
import com.pdm2.trabalho6.model.Pessoa;
import com.pdm2.trabalho6.databinding.ItemImcBinding;
import com.pdm2.trabalho6.util.IMC;

import java.util.ArrayList;
import java.util.List;

public class IMCAdapter extends RecyclerView.Adapter<IMCAdapter.ViewHolder> {

    private List<Pessoa> pessoas = new ArrayList<>();

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemImcBinding binding = DataBindingUtil.inflate(
                LayoutInflater.from(parent.getContext()),
                R.layout.item_imc,
                parent,
                false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Pessoa pessoa = pessoas.get(position);

        holder.binding.setPessoa(pessoa);
        holder.binding.setCategoria(IMC.calcularIndiceCategoriaIMC(pessoa.getMassa(), pessoa.getAltura()));
        holder.binding.executePendingBindings();
    }

    @Override
    public int getItemCount() {
        return pessoas.size();
    }

    public void substituirLista(List<Pessoa> novaLista) {
        pessoas.clear();
        if (novaLista != null) {
            pessoas.addAll(novaLista);
        }
        notifyDataSetChanged();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ItemImcBinding binding;

        public ViewHolder(ItemImcBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
