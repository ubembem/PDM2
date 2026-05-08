package com.pdm2.prova1treino.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;

import com.pdm2.prova1treino.R;
import com.pdm2.prova1treino.model.Aluno;
import com.pdm2.prova1treino.databinding.FragmentAlunoBinding;

import java.util.List;

public class AlunoAdapter extends BaseAdapter {
    private FragmentAlunoBinding binding;
    private LayoutInflater inflater;
    private List<Aluno> itens;
    public AlunoAdapter(Context context, List<Aluno> itens) {
        this.itens = itens;
        this.inflater = LayoutInflater.from(context);
    }
    @Override
    public int getCount() {
        return itens.size();
    }
    @Override
    public Aluno getItem(int position) {
        return itens.get(position);
    }
    @Override
    public long getItemId(int position) {
        return position;
    }
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            binding = FragmentAlunoBinding.inflate(inflater, parent, false);
            convertView = binding.getRoot();
            convertView.setTag(binding);
        } else {
            binding = (FragmentAlunoBinding) convertView.getTag();
        }


        Aluno item = getItem(position);
        if (item != null) {
            binding.setAluno(item);
            binding.executePendingBindings();
        }

        return convertView;
    }
}
