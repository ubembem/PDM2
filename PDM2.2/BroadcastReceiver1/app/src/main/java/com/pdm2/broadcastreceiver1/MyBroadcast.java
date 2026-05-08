package com.pdm2.broadcastreceiver1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;

public class MyBroadcast extends BroadcastReceiver {
    private FragmentActivity fragmentActivity;

    public MyBroadcast(FragmentActivity fragmentActivity) {
        this.fragmentActivity = fragmentActivity;
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        if(Intent.ACTION_AIRPLANE_MODE_CHANGED.equals(intent.getAction())){
            boolean status = intent.getBooleanExtra("state",false);
            String msg = null;
            if(status){
                msg = "modo avião ativado!!";
            }else{
                msg = "modo avião desativado!!";
            }

            AlertDialogModoAviao  dialog = new AlertDialogModoAviao(msg);
            dialog.show(fragmentActivity.getSupportFragmentManager(),"dialog");
        }//
    }
}//class