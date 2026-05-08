package com.pdm2.aula28abril26datepicker;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private TextView textView;
    private DatePicker datePicker;
    private Button buttonDate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        textView = findViewById(R.id.textViewDate);
        datePicker = findViewById(R.id.datePicker);
        buttonDate = findViewById(R.id.buttonDate);
    }

    public void clicar(View view) {
        textView.setText(obterData());
    }

    private String obterData() {
        int dia = 0, mes =0, ano =0;
        String date = "";
        dia = datePicker.getDayOfMonth();
        mes = datePicker.getMonth()+1;
        ano = datePicker.getYear();
        date = dia+"/"+mes+"/"+ano;
        return date;
    }
}