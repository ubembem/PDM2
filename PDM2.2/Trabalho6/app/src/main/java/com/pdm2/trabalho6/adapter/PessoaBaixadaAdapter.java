package com.pdm2.trabalho6.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.pdm2.trabalho6.databinding.ItemPessoasBaixadoBinding;
import com.pdm2.trabalho6.R;
import com.pdm2.trabalho6.model.Pessoa;
import java.util.ArrayList;
import java.util.List;

public class PessoaBaixadaAdapter extends RecyclerView.Adapter<PessoaBaixadaAdapter.ViewHolder> {
    private List<Pessoa> pessoas = new ArrayList<>();

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemPessoasBaixadoBinding binding = DataBindingUtil.inflate(LayoutInflater.from(parent.getContext()),
                R.layout.item_pessoas_baixado,
                parent,
                false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Pessoa pessoa = pessoas.get(position);
        holder.binding.setPessoa(pessoa);
        holder.binding.executePendingBindings();

    }

    @Override
    public int getItemCount() {
        return pessoas.size();
    }

    public void substituirLista(List<Pessoa> pessoaNew) {
        pessoas.clear();
        if(pessoaNew !=null){
            pessoas.addAll(pessoaNew);
        }
        notifyDataSetChanged();
    }

    static class ViewHolder extends RecyclerView.ViewHolder{
        ItemPessoasBaixadoBinding binding;

        public ViewHolder(ItemPessoasBaixadoBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }//inner class
}//class