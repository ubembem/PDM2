package com.pdm2.broadcastreceiver1;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

public class AlertDialogModoAviao extends DialogFragment {
    private String mensagem;

    public AlertDialogModoAviao(String mensagem) {
        this.mensagem = mensagem;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        return new AlertDialog.Builder(getActivity())
                .setTitle("Modo Avião")
                .setMessage(mensagem)
                .setPositiveButton("OK", null)
                .create();
    }
}//class
