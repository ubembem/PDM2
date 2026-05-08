package com.pdm2.mapaaula2.helper;

import android.Manifest;
import android.app.Activity;
import android.content.pm.PackageManager;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class PermissionHelper {

    public static final int REQUEST_CODE = 101;

    public static final String[] PERMISSOES = {
            Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.ACCESS_COARSE_LOCATION,
            Manifest.permission.POST_NOTIFICATIONS
    };

    public static boolean temPermissao(Activity activity) {
        for (String permissao : PERMISSOES) {
            if (ContextCompat.checkSelfPermission(activity, permissao)
                    != PackageManager.PERMISSION_GRANTED) {
                return false;
            }
        }
        return true;
    }

    public static void solicitarPermissao(Activity activity) {
        ActivityCompat.requestPermissions(activity, PERMISSOES, REQUEST_CODE);
    }
}