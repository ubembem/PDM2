package com.example.ulissesdasilvabembem.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.example.ulissesdasilvabembem.databinding.ItemAlunoBinding;
import com.example.ulissesdasilvabembem.model.Aluno;
import java.util.List;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class AlunoAdapter extends RecyclerView.Adapter<AlunoAdapter.AlunoViewHolder> {
    private List<Aluno> alunos;
    public AlunoAdapter(List<Aluno> alunos) {
        this.alunos = alunos;
    }
    public List<Aluno> getAlunos() {
        return alunos;
    }
    public void setAlunos(List<Aluno> alunos) {
        this.alunos = alunos;
    }
    @NonNull
    @Override
    public AlunoAdapter.AlunoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemAlunoBinding binding = ItemAlunoBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new AlunoAdapter.AlunoViewHolder(binding);
    }
    @Override
    public void onBindViewHolder(@NonNull AlunoAdapter.AlunoViewHolder holder, int position) {
        holder.binding.setAluno(alunos.get(position));
    }
    @Override
    public int getItemCount() {
        return alunos.size();
    }
    public static class AlunoViewHolder extends RecyclerView.ViewHolder {
        ItemAlunoBinding binding;
        public AlunoViewHolder(ItemAlunoBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
