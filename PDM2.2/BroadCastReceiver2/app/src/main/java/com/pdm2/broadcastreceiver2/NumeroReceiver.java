package com.pdm2.broadcastreceiver2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;


public class NumeroReceiver extends BroadcastReceiver {
    private static final String ACTION_NUMERO = "com.pdm2.BroadCastReceiver2.ACTION_NUMERO";
    @Override
    public void onReceive(Context context, Intent intent) {
        if(ACTION_NUMERO.equals(intent.getAction())){
            Integer numero = intent.getIntExtra("numero",-1);
            Log.d(NumeroReceiver.class.getName(), numero.toString());
            Intent activityIntent = new Intent(context,SegundaActivity.class);
            activityIntent.putExtra("numero",numero);
            activityIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            context.startActivity(activityIntent);
        }//if
    }//onReceive
}//class
