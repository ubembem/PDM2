package com.pdm2.aula28abril26alarmmanager;

import android.Manifest;
import android.app.Activity;
import android.content.pm.PackageManager;
import android.os.Build;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class PermissionHelper {
    public static final int REQUEST_NOTIFICACAO = 100;
    private AppCompatActivity activity;
    public PermissionHelper(AppCompatActivity activity) {
        this.activity = activity;
    }
    public boolean temPermissaoNotificacao() {
        return ContextCompat.checkSelfPermission(activity,
                Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED;
    }
    public void solicitarPermissao(int requestCode) {
        if (ActivityCompat.shouldShowRequestPermissionRationale(activity,
                Manifest.permission.POST_NOTIFICATIONS)) {
            Toast.makeText(activity,
                    "A permissão é necessária." ,
                    Toast.LENGTH_LONG).show();
        }
        ActivityCompat.requestPermissions(
                activity,
                new String[]{Manifest.permission.POST_NOTIFICATIONS},
                requestCode
        );
    }
}