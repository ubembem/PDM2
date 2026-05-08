package com.pdm2.service.help;

import android.Manifest;
import android.app.Activity;
import android.content.pm.PackageManager;
import android.os.Build;

public class PermissionHelper {

    public static final int REQUEST_CODE = 101;

    private Activity activity;

    public PermissionHelper(Activity activity) {
        this.activity = activity;
    }

    public boolean temPermissao() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU)
            return true;
        int status = activity.checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS);
        return status == PackageManager.PERMISSION_GRANTED;
    }

    public void solicitarPermissao() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            activity.requestPermissions(
                    new String[]{Manifest.permission.POST_NOTIFICATIONS},
                    REQUEST_CODE
            );
        }
    }
}