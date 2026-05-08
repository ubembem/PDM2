package com.pdm2.chamadatelefonicapermissao;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {
    private static final String PERMISSAO = Manifest.permission.CALL_PHONE;
    private static final int REQUEST_CODE = 1;
    private static final String TELEFONE = "tel:+5563984151729";
    private Button button;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        button = findViewById(R.id.btLigar);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                solicitarPermissao();
            }
        });
    }

    private void solicitarPermissao() {
        int temPermissao = ContextCompat.checkSelfPermission(this,PERMISSAO);
        if(temPermissao == PackageManager.PERMISSION_GRANTED){
            fazerLigacao();
        }else{
            ActivityCompat.requestPermissions(this, new String[]{PERMISSAO},REQUEST_CODE);
        }
    }

    private void fazerLigacao() {
        Intent intent = new Intent(Intent.ACTION_CALL, Uri.parse(TELEFONE));
        startActivity(intent);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if(requestCode == REQUEST_CODE){
            if(grantResults.length>0 && grantResults[0] == PackageManager.PERMISSION_GRANTED){
                fazerLigacao();
            }else if(ActivityCompat.shouldShowRequestPermissionRationale(this,PERMISSAO)){
                PermissionDialogFragment dialog = new PermissionDialogFragment();
                dialog.show(getSupportFragmentManager(),"dialog");
            }else{
                finish();
            }
        }
    }
}//class
