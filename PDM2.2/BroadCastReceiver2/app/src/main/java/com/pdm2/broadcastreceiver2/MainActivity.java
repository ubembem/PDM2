package com.pdm2.broadcastreceiver2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


import java.util.Random;


public class MainActivity extends AppCompatActivity {
    private static final String ACTION_NUMERO = "com.pdm2.broadcastreceiver2.ACTION_NUMERO";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        Button button = findViewById(R.id.btGerar);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Integer numero = new Random().nextInt(100)+1;
                Intent intent = new Intent(ACTION_NUMERO);
                intent.setPackage("com.pdm2.BroadCastReceiver2");
                intent.putExtra("numero",numero);
                Toast.makeText(MainActivity.this, numero.toString(), Toast.LENGTH_SHORT).show();
                sendBroadcast(intent);
            }
        });
    }
}
