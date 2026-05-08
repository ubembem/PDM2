package com.example.appmvvm_04;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.example.appmvvm_04.databinding.ItemAlunoBinding;
import java.util.ArrayList;
import java.util.List;

public class AlunoAdapter extends RecyclerView.Adapter<AlunoAdapter.ViewHolder> {

    private List<Aluno> alunos = new ArrayList<>();


    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
         ItemAlunoBinding binding = DataBindingUtil.inflate(LayoutInflater.from(parent.getContext()),
                R.layout.item_aluno,
                parent,
                false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Aluno  aluno = alunos.get(position);
        holder.binding.setAluno(aluno);
        holder.binding.executePendingBindings();

    }

    @Override
    public int getItemCount() {
        return alunos.size();
    }

    public void substituirLista(List<Aluno> alunosNew) {
        alunos.clear();
        if(alunos!=null){
            alunos.addAll(alunosNew);
        }
        notifyDataSetChanged();
    }

    static class ViewHolder extends RecyclerView.ViewHolder{
        ItemAlunoBinding binding;

        public ViewHolder(ItemAlunoBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }//inner class
}//class
