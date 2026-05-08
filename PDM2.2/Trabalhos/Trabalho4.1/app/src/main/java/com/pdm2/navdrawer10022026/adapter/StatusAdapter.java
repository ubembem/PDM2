package com.pdm2.navdrawer10022026.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.pdm2.navdrawer10022026.R;
import com.pdm2.navdrawer10022026.databinding.ItemEstudanteBinding;
import com.pdm2.navdrawer10022026.model.Student;
import java.util.ArrayList;
import java.util.List;

public class StatusAdapter extends RecyclerView.Adapter<StatusAdapter.ViewHolder> {

    private List<Student> estudantes = new ArrayList<>();

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemEstudanteBinding binding = DataBindingUtil.inflate(
                LayoutInflater.from(parent.getContext()),
                R.layout.item_estudante,
                parent,
                false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Student estudante = estudantes.get(position);

        holder.binding.setEstudante(estudante);
        holder.binding.setStatus(estudante.getStatusAprovacao());
        holder.binding.tvStatus.setTextColor(
                holder.binding.getRoot().getContext().getColor(estudante.getCorStatus())
        );

        holder.binding.executePendingBindings();
    }

    @Override
    public int getItemCount() {
        return estudantes.size();
    }

    public void substituirLista(List<Student> novaLista) {
        estudantes.clear();
        if (novaLista != null) {
            estudantes.addAll(novaLista);
        }
        notifyDataSetChanged();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ItemEstudanteBinding binding;

        public ViewHolder(ItemEstudanteBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
