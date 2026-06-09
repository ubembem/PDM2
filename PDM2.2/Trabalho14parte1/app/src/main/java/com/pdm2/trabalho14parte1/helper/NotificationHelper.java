package com.pdm2.trabalho14parte1.helper;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

import com.pdm2.trabalho14parte1.R;

public class NotificationHelper {
    public static final String CANAL_ID = "canal_notificacao";
    private static final String CHANNEL_ID = "music_channel";
    public static final int NOTIFICACAO_ID = 100;
    private final Context context;
    public NotificationHelper(Context context) {
        this.context = context;
    }
    @SuppressLint("MissingPermission")
    public void gerarNotificacao(String titulo, String conteudo) {
        criarCanal();

        Bitmap bitmap = BitmapFactory.decodeResource(context.getResources(), R.drawable.ic_launcher_background);
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CANAL_ID)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle(titulo)
                .setContentText(conteudo)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setAutoCancel(true)
                .setLargeIcon(bitmap)
                .setStyle(new NotificationCompat.BigTextStyle()
                        .bigText("Notificação"));
        NotificationManagerCompat nm = NotificationManagerCompat.from(context);
        nm.notify(NOTIFICACAO_ID, builder.build());
    }

    @SuppressLint("MissingPermission")
    public void notificacaoDadosBaixados(){
        criarCanal();
        Bitmap bitmap = BitmapFactory.decodeResource(context.getResources(), R.drawable.ic_launcher_background);
        //tinha colocado essa parte para fazer a notificaçao sumir, porém como estou fazendo com que alguns elementos nao
        //seja exibido na tela, acaba que a activity é reiniciada e para de exibir a lista e volta a exibir os timePicker
        //ver como vou fazer para retirar isso depois.
        //Intent fecharNotificacao = new Intent(context, com.pdm2.trabalho14parte1.presentation.activity.MainActivity.class);
        //PendingIntent pi = PendingIntent.getActivity(context, 0, fecharNotificacao, PendingIntent.FLAG_IMMUTABLE);
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CANAL_ID)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle("Dados baixados!")
                .setContentText("Os dados foram baixados, clique no para exibir o conteúdo!")
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setAutoCancel(true)
                .setLargeIcon(bitmap)
                //.setContentIntent(pi)
                .setStyle(new NotificationCompat.BigTextStyle()
                        .bigText("Dados prontos."));
        NotificationManagerCompat nm = NotificationManagerCompat.from(context);
        nm.notify(NOTIFICACAO_ID, builder.build());
    }

    public static Notification createNotificationMusic(Context context) {
        NotificationManager manager = (NotificationManager)
                context.getSystemService(Context.NOTIFICATION_SERVICE);
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID,
                    "Music Service",
                    NotificationManager.IMPORTANCE_LOW
            );
            manager.createNotificationChannel(channel);
        }

        //intent para encerrar a música
        Intent stopIntent = new Intent(context, com.pdm2.trabalho14parte1.service.MusicaService.class);
        stopIntent.setAction("STOP_MUSICA");

        int flags = PendingIntent.FLAG_IMMUTABLE;

        PendingIntent pi = PendingIntent.getService(context, 0, stopIntent, PendingIntent.FLAG_IMMUTABLE);
        return new NotificationCompat.Builder(context, CHANNEL_ID)
                .setContentTitle("Reproduzindo música")
                .setContentText("A música está tocando em segundo plano")
                .setSmallIcon(android.R.drawable.ic_media_play)
                .addAction(android.R.drawable.ic_media_pause, "Parar música", pi)
                .setOngoing(true)
                .build();
    }

    private void criarCanal() {
        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            CharSequence nome = "Canal Notificação";
            String descricao = "Canal para notificações padrão";
            int importancia = NotificationManager.IMPORTANCE_DEFAULT;
            NotificationChannel canal = new NotificationChannel(CANAL_ID, nome, importancia);
            canal.setDescription(descricao);
            NotificationManager nm = context.getSystemService(NotificationManager.class);
            nm.createNotificationChannel(canal);
        }
    }
}