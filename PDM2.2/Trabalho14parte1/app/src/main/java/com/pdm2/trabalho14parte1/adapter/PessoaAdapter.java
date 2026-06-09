package com.pdm2.trabalho14parte1.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.pdm2.trabalho14parte1.R;
import com.pdm2.trabalho14parte1.data.local.entity.Pessoa;

import java.util.ArrayList;
import java.util.List;

public class PessoaAdapter extends RecyclerView.Adapter<PessoaAdapter.ViewHolder> {
    private Context context;
    private List<Pessoa> itemModelArrayList;
    private OnItemClickListener listener;
    public PessoaAdapter(Context context, List<Pessoa> itemModelArrayList, OnItemClickListener listener) {
        this.context = context;
        this.itemModelArrayList = itemModelArrayList;
        this.listener = listener;
    }
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_lista, parent, false);
        return new ViewHolder(view);
    }
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Pessoa item = itemModelArrayList.get(position);
        holder.nome.setText(item.getNome());
        holder.anoNasc.setText(String.valueOf(item.getAnoNascimento()));
        holder.altura.setText(String.valueOf(item.getAltura()));
        holder.peso.setText(String.valueOf(item.getPeso()));
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(item);
            }
        });
    }
    @Override
    public int getItemCount() {
        return itemModelArrayList.size();
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView nome, anoNasc, altura, peso;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            nome = itemView.findViewById(R.id.tvNome);
            anoNasc = itemView.findViewById(R.id.tvAnoNasc);
            altura = itemView.findViewById(R.id.tvAltura);
            peso = itemView.findViewById(R.id.tvPeso);
        }
    }
    public interface OnItemClickListener {
        void onItemClick(Pessoa item);
    }
}