package com.pdm2.aula28abril26alarmmanager;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

public class AlarmReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        Log.e("PDM2", "Alarme disparado");
        NotificationHelper.gerarNotificacao(context, "Alarme", "Alarme disparado");
        Intent i = new Intent(context, SegundaActivity.class);
        i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        context.startActivity(i);
    }
}
