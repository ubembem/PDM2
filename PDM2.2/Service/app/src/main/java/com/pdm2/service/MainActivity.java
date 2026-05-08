package com.pdm2.service;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.pdm2.service.help.PermissionHelper;

public class MainActivity extends AppCompatActivity {
    private PermissionHelper permissionHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        permissionHelper = new PermissionHelper(this);

        Button btnStart = findViewById(R.id.btnStart);
        Button btnStop = findViewById(R.id.btnStop);

        btnStart.setOnClickListener(v -> {
            if (permissionHelper.temPermissao()) {
                Intent intent = new Intent(this, MusicService.class);

                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    startForegroundService(intent);
                } else {
                    startService(intent);
                }

                Toast.makeText(this, "Serviço iniciado!", Toast.LENGTH_SHORT).show();
            } else {
                permissionHelper.solicitarPermissao();
            }
        });

        btnStop.setOnClickListener(v -> {
            stopService(new Intent(this, MusicService.class));
        });
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {

        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == PermissionHelper.REQUEST_CODE) {
            if (permissionHelper.temPermissao()) {
                Toast.makeText(this, "Permissão concedida!", Toast.LENGTH_SHORT).show();
                startService(new Intent(this, MusicService.class));
            } else {
                Toast.makeText(this, "Permissão negada!", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
