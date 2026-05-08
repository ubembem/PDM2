package com.pdm2.aula28abril26alarmmanager;

import android.content.pm.PackageManager;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private Button button1, button2;
    private TimePicker timePicker;
    //private AlarmUtil alarmUtil;
    private AlarmRTC alarmRTC;
    private PermissionHelper permissionHelper;
    private NotificationHelper notificationHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        NotificationHelper.criarCanal(this);

        permissionHelper = new PermissionHelper(this);
        permissionHelper.temPermissaoNotificacao();
        permissionHelper.solicitarPermissao(100);

        button1 = findViewById(R.id.button1);
        button2 = findViewById(R.id.button2);
        timePicker = findViewById(R.id.timePicker);
        timePicker.setIs24HourView(true);
        //alarmUtil = new AlarmUtil();
        alarmRTC = new AlarmRTC();
    }//onCreate

    public void adicionar(View view) {
        int hour = timePicker.getHour();
        int minute = timePicker.getMinute();
        if(view.getId() == R.id.button1){
            button1.setBackgroundColor(Color.GREEN);
            //alarmUtil.adicionarAlarm(MainActivity.this, hour, minute, 1);
            alarmRTC.adicionarAlarm(MainActivity.this, hour, minute, 1);
        }else{
            button2.setBackgroundColor(Color.GREEN);
            //alarmUtil.adicionarAlarm(MainActivity.this, hour, minute, 2);
            alarmRTC.adicionarAlarm(MainActivity.this, hour, minute, 2);
        }
    }//método

    @Override
    protected void onDestroy() {
        super.onDestroy();
        //alarmUtil.cancelarAlarm(MainActivity.this);
        alarmRTC.cancelarAlarm(MainActivity.this);

    }

    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == PermissionHelper.REQUEST_NOTIFICACAO) {
            if (grantResults.length > 0 &&
                    grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this,
                        "Permissão concedida",
                        Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this,
                        "Permissão negada",
                        Toast.LENGTH_LONG).show();
            }
        }
    }
}