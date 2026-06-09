package com.pdm2.tarefa08appcliente;

import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;

import androidx.appcompat.app.AlertDialog;

public class AlertDialogHelper {

    public interface CallBackAlertUsuario{
        void atualizar(Contato contado);
        void remover(Contato contato);
    }

    public static void mostrarOpcoes(Context context, Contato contatoSelecionado, CallBackAlertUsuario opcaoEscolhida){
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("Escolhar uma opção: ");
        builder.setCancelable(true);
        builder.setNegativeButton("Cancelar", null);

        builder.setItems(
                new String[]{"Atualizar", "Remover"},
                (dialog, which) -> {
                    switch (which) {
                        case 0:
                            abrirDialogAtualizar(context, contatoSelecionado, opcaoEscolhida);
                            break;
                        case 1:
                            opcaoEscolhida.remover(contatoSelecionado);
                            break;
                    }
                });
        AlertDialog dialog = builder.create();
        dialog.show();
    }

    public static void abrirDialogAtualizar(Context context, Contato contatoSelecionado, CallBackAlertUsuario opcaoEscolhida) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("Atualizar contato");
        builder.setCancelable(true);

        LayoutInflater layoutInflater = LayoutInflater.from(context);
        View view = layoutInflater.inflate(R.layout.dialog_contato, null);
        builder.setView(view);

        EditText etNome = view.findViewById(R.id.etNome);
        EditText etTelefone = view.findViewById(R.id.etTelefone);

        etNome.setText(contatoSelecionado.getNome());
        etTelefone.setText(contatoSelecionado.getTelefone());

        builder.setPositiveButton("Atualizar", null);
        builder.setNegativeButton("Cancelar", null);

        AlertDialog dialog = builder.create();
        dialog.show();

        dialog.getButton(DialogInterface.BUTTON_NEGATIVE).setOnClickListener(v -> dialog.dismiss());

        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            String novoNome = etNome.getText().toString().trim();
            String novoTelefone = etTelefone.getText().toString().trim();

            if (!novoNome.isEmpty() && !novoTelefone.isEmpty()) {
                contatoSelecionado.setNome(novoNome);
                contatoSelecionado.setTelefone(novoTelefone);

                opcaoEscolhida.atualizar(contatoSelecionado);
                dialog.dismiss();
            } else {
                if (novoNome.isEmpty()) etNome.setError("Campo obrigatório");
                if (novoTelefone.isEmpty()) etTelefone.setError("Campo obrigatório");
            }
        });//dialogPositivoButton
    }//abrir dialogAtualizar
}