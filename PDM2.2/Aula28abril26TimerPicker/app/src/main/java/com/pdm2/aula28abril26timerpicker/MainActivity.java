package com.pdm2.aula28abril26timerpicker;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private TimePicker timePicker;
    private Button button;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        timePicker = findViewById(R.id.timePicker);
        timePicker.setIs24HourView(true);
        button = findViewById(R.id.button);

    }

    public void clicar(View view) {
        obter();
    }//metodoClicar

    private void obter() {
        int hora = 0;
        int minuto = 0;
        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            hora = timePicker.getHour();
            minuto = timePicker.getMinute();
        } else {
            hora = timePicker.getCurrentHour();
            minuto = timePicker.getCurrentMinute();
        }//else
        String tempo = hora + ":" + minuto;
        Toast.makeText(this, tempo, Toast.LENGTH_SHORT).show();
    }//metodoObter
}//classe