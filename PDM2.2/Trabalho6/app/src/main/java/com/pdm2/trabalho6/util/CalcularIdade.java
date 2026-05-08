package com.pdm2.trabalho6.util;

import com.pdm2.trabalho6.model.Pessoa;
import java.util.ArrayList;
import java.util.List;

public class CalcularIdade {
    public List<Pessoa> calcularMaiorEMenorIdade(List<Pessoa> lista) {
        if (lista.isEmpty()){
            return null;
        }

        Pessoa maisNova = lista.get(0);
        Pessoa maisVelha = lista.get(0);

        for (Pessoa p : lista) {
            if (p.getIdade() < maisNova.getIdade()) {
                maisNova = p;
            }
            if (p.getIdade() > maisVelha.getIdade()) {
                maisVelha = p;
            }
        }
        List<Pessoa> pessoasMaisNovaEvelha = new ArrayList<>();
        pessoasMaisNovaEvelha.add(maisNova);
        pessoasMaisNovaEvelha.add(maisVelha);
        return pessoasMaisNovaEvelha;
    }
}
