package com.example.appmvvm_04;

import java.util.ArrayList;
import java.util.List;
public class AlunoRepositorio {
    public static List<Aluno> obterDadosAlunos() {
        List<Aluno> listaAlunos = new ArrayList<>();
        listaAlunos.add(new Aluno("Ana", 6));
        listaAlunos.add(new Aluno("Rodrigo", 8));
        listaAlunos.add(new Aluno("Paulo", 7));
        return listaAlunos;
    }
}

