package com.pdm2.navdrawer10022026.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.pdm2.navdrawer10022026.R;
import com.pdm2.navdrawer10022026.databinding.ItemEstudanteBaixadoBinding;
import com.pdm2.navdrawer10022026.model.Student;
import java.util.ArrayList;
import java.util.List;

public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.ViewHolder> {

    private List<Student> estudantes = new ArrayList<>();


    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemEstudanteBaixadoBinding binding = DataBindingUtil.inflate(LayoutInflater.from(parent.getContext()),
                R.layout.item_estudante_baixado,
                parent,
                false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Student estudante = estudantes.get(position);
        holder.binding.setEstudante(estudante);
        holder.binding.executePendingBindings();

    }

    @Override
    public int getItemCount() {
        return estudantes.size();
    }

    public void substituirLista(List<Student> studentNew) {
        estudantes.clear();
        if(estudantes!=null){
            estudantes.addAll(studentNew);
        }
        notifyDataSetChanged();
    }

    static class ViewHolder extends RecyclerView.ViewHolder{
        ItemEstudanteBaixadoBinding binding;

        public ViewHolder(ItemEstudanteBaixadoBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }//inner class
}//class