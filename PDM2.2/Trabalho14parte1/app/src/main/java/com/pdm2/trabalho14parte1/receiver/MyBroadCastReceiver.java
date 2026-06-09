package com.pdm2.trabalho14parte1.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

import com.pdm2.trabalho14parte1.data.local.database.BancoHelper;
import com.pdm2.trabalho14parte1.data.local.entity.Pessoa;
import com.pdm2.trabalho14parte1.data.remote.Repositorio;
import com.pdm2.trabalho14parte1.helper.NotificationHelper;

import java.util.List;

public class MyBroadCastReceiver extends BroadcastReceiver {
    Repositorio repository;
    List<Pessoa> pessoas;
    @Override
    public void onReceive(Context context, Intent intent) {
        Log.d("TAG", "hora de estudar!!");
        repository = new Repositorio();
        carregarDados(context);
    }

    public void carregarDados(Context context) {
        repository.obterDados(new Repositorio.Callback() {
            @Override
            public void sucesso(List<Pessoa> pessoaList) throws RuntimeException {
                pessoas = pessoaList;
                BancoHelper banco = new BancoHelper(context);
                banco.addListaInicial(pessoaList);

                Intent avisoIntent = new Intent("DADOS_BAIXADOS");
                context.sendBroadcast(avisoIntent);

                NotificationHelper notificationHelper = new NotificationHelper(context);
                notificationHelper.notificacaoDadosBaixados();
            }

            @Override
            public void erro(String mensagem) {
                String erro = mensagem;
            }
        });
    }

    public List<Pessoa> getPessoas() {
        return pessoas;
    }
}
