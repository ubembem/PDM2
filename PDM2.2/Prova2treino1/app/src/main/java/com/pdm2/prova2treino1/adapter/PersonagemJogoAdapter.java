package com.pdm2.prova2treino1.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.pdm2.prova2treino1.R;
import com.pdm2.prova2treino1.model.Personagem;
import com.squareup.picasso.Picasso;
import java.util.List;

public class PersonagemJogoAdapter extends RecyclerView.Adapter<PersonagemJogoAdapter.ViewHolder> {
    private Context context;
    private List<Personagem> personagemList;

    public PersonagemJogoAdapter(Context context, List<Personagem> personagemList) {
        this.context = context;
        this.personagemList = personagemList;
    }

    public void atualizarLista(List<Personagem> novaLista){
        this.personagemList = novaLista;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_personagem_jogo, parent, false);
        return new ViewHolder(view);
    }
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Personagem item = personagemList.get(position);
        holder.textView.setText(item.getName());
        holder.tvId.setText(String.valueOf(item.getId()));
        holder.textViewPoder.setText(String.valueOf(item.getPower()));
        Picasso.get().load(item.getImageUrl()).into(holder.imageView);
    }
    @Override
    public int getItemCount() {
        if (personagemList == null) {
            return 0;
        }
        return personagemList.size();
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        TextView textView, textViewPoder, tvId;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.imageViewPersonagem);
            textView = itemView.findViewById(R.id.textViewPersonagem);
            textViewPoder = itemView.findViewById(R.id.textViewPoder);
            tvId = itemView.findViewById(R.id.textViewId);
        }
    }
}

