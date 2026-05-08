package com.pdm2.broadcastreceiver2;

import android.os.Bundle;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class SegundaActivity extends AppCompatActivity {
    private TextView textViewNumero;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.segunda_activity);
        textViewNumero = findViewById(R.id.textViewNumero);
        int num = getIntent().getIntExtra("numero",0);
        textViewNumero.setText(String.valueOf(num));
    }
}