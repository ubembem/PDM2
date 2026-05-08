package com.pdm2.aula28abril26alarmmanager;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;

public class AlarmUtil {
    private AlarmManager alarmManager;
    private PendingIntent pendingIntent;

    public void adicionarAlarm(Context context, int hora, int minuto, int tipo){
        alarmManager = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);
        pendingIntent = criarPendinIntent(context);
        long disparoSuperido = SystemClock.elapsedRealtime();
        if(tipo == 1){
            alarmManager.set(AlarmManager.ELAPSED_REALTIME_WAKEUP, disparoSuperido, pendingIntent);
        }else{
            long intervalo = 60*1000; // 1 minuto
            alarmManager.setInexactRepeating(
                AlarmManager.ELAPSED_REALTIME_WAKEUP,
                disparoSuperido,
                intervalo, pendingIntent);
        }
    }//método

    private static PendingIntent criarPendinIntent(Context c) {
        Intent intent = new Intent(c, AlarmReceiver.class);
        return PendingIntent.getBroadcast(c, 0, intent, PendingIntent.FLAG_IMMUTABLE);
    }

    public void cancelarAlarm(MainActivity mainActivity){
        if(alarmManager != null){
            alarmManager.cancel(pendingIntent);
        }
    }
}
