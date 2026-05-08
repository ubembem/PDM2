package com.pdm2.trabalho6.helper;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;

import androidx.core.app.NotificationCompat;

public class NotificationHelper {
    private static final String CHANNEL_ID = "canal_local";

    public static void criarCanalNotificacao(Context context) {
        NotificationChannel channel = new NotificationChannel(
                CHANNEL_ID,
                "Atualização de dados",
                NotificationManager.IMPORTANCE_DEFAULT);
        channel.setDescription("Notificar quando os dados forem baixados");
        NotificationManager manager = context.getSystemService(NotificationManager.class);
        if (manager != null) manager.createNotificationChannel(channel);
    }

    public static void mostrarNotificacao(Context context) {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_ID)
                .setSmallIcon(android.R.drawable.ic_menu_info_details)
                .setContentTitle("Dados carregados com sucesso")
                .setContentText( "Foram carregadas os dados das pessoas.")
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setAutoCancel(true);

        NotificationManager manager = context.getSystemService(NotificationManager.class);
        if (manager != null) {
            manager.notify(1002, builder.build());
        }
    }
}