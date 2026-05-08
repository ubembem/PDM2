package com.prova2.ulissesdasilvabembem.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.prova2.ulissesdasilvabembem.R;
import com.prova2.ulissesdasilvabembem.model.Personagem;
import com.squareup.picasso.Picasso;
import java.util.List;

public class PersonagemAdapter extends RecyclerView.Adapter<PersonagemAdapter.ViewHolder> {
    private List<Personagem> lista;
//usar o boner ou invisible para adicionar o valor da habilidade
    public PersonagemAdapter(List<Personagem> lista) {
        this.lista = lista;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_personagem, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Personagem p = lista.get(position);
        holder.tvNome.setText(p.getName());
        holder.tvId.setText("ID: " + p.getId());
        Picasso.get().load(p.getImageUrl()).into(holder.img);
    }

    @Override
    public int getItemCount() { return lista.size(); }

    public void atualizar(List<Personagem> novaLista) {
        this.lista.clear();
        this.lista = novaLista;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNome, tvId;
        ImageView img;
        public ViewHolder(View v) {
            super(v);
            tvNome = v.findViewById(R.id.txtNome);
            tvId = v.findViewById(R.id.txtId);
            img = v.findViewById(R.id.imgPersonagem);
        }
    }
}
