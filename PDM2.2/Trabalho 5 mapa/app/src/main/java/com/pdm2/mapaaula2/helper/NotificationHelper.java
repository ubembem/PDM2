package com.pdm2.mapaaula2.helper;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;

import androidx.core.app.NotificationCompat;

public class NotificationHelper {

    private static final String CHANNEL_ID = "canal_local";

    public static void criarCanalNotificacao(Context context) {
        NotificationChannel channel = new NotificationChannel(
                CHANNEL_ID,
                "Localização em tempo real",
                NotificationManager.IMPORTANCE_DEFAULT);
        channel.setDescription("Notificações de atualização de localização");

        NotificationManager manager = context.getSystemService(NotificationManager.class);
        if (manager != null) {
            manager.createNotificationChannel(channel);
        }
    }


    public static void mostrarNotificacao(Context context, String title, String message) {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_ID)
                .setSmallIcon(android.R.drawable.ic_menu_mylocation)
                .setContentTitle(title)
                .setContentText(message)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setAutoCancel(true);

        NotificationManager manager = context.getSystemService(NotificationManager.class);
        if (manager != null) {
            manager.notify(1001, builder.build());
        }
    }
}