package com.pdm2.aula2;

import java.util.ArrayList;
import java.util.List;

public class ProcessarAluno {

    public List<String> processarAprovados(List<Aluno> dadosBaixados){
        List<String> aprovados = new ArrayList<>();
            double media = 0;
            //fazer a selecao de alunos aprovados aqui
            if(dadosBaixados != null){
                for(Aluno aluno : dadosBaixados){
                    if(aluno.passou()){
                        aprovados.add(aluno.getNome());
                    }
                    media += aluno.getIdade();
                }
            }
        return aprovados;
    }

//Calculo da media das idades dos alunos, mesmo codigo de cima praticamente
    public double processarIdadeMedia(List<Aluno> dadosBaixados){
        double media = 0;

        if(dadosBaixados != null){
            for(Aluno aluno : dadosBaixados){
                media += aluno.getIdade();
            }
            return  media / dadosBaixados.size();
        }
        return 0;
    }
}
