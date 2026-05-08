package com.pdm2.aula28abril26alarmmanager;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import java.util.Calendar;

public class AlarmRTC {
    private AlarmManager alarmManager ;
    private PendingIntent pendingIntent;

    public void cancelarAlarm(Context c) {
        if (alarmManager != null) {
            alarmManager.cancel(pendingIntent);
        }
    }//method


    private static PendingIntent criarPendinIntent(Context c) {
        Intent intent = new Intent(c, AlarmReceiver.class);
        return PendingIntent.getBroadcast(c, 0, intent, PendingIntent.FLAG_IMMUTABLE);

    }//method


    public void adicionarAlarm(Context c, int hora, int minuto, int tipo) {
        alarmManager = (AlarmManager) c.getSystemService(Context.ALARM_SERVICE);
        pendingIntent = criarPendinIntent(c);


        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.set(Calendar.HOUR_OF_DAY, hora);
        calendar.set(Calendar.MINUTE, minuto);


        if (tipo == 1) {


            alarmManager.set(AlarmManager.RTC_WAKEUP,
                    calendar.getTimeInMillis(),
                    pendingIntent);


        }
        else{
            long intervalo = 60 * 1000;
            alarmManager.setInexactRepeating(
                    AlarmManager.RTC_WAKEUP,
                    calendar.getTimeInMillis(),
                    intervalo,
                    pendingIntent
            );
        }

    }//method
}//class
