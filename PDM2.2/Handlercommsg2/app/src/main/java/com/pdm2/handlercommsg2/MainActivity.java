package com.pdm2.handlercommsg2;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private TextView textViewNumber;
    private Button buttonClicar;
    private Handler handler;
    private static final String TAG = "Thread-MAIN";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        textViewNumber = findViewById(R.id.textViewNumber);
        buttonClicar = findViewById(R.id.buttonClicar);
        handler = new Handler(Looper.getMainLooper()) {
            @Override
            public void handleMessage(@NonNull Message msg) {
                textViewNumber.setText(String.valueOf(msg.arg1));
                Log.i(TAG, "UI atualizada na thread: " + Thread.currentThread());
            }
        };
    }

    public void clicar(View view) {
        buttonClicar.setEnabled(false);
        new Thread(() -> {
            Random random = new Random();
            for (int i = 0; i < 10; i++) {
                int num = random.nextInt(21);
                Message msg = handler.obtainMessage();
                msg.arg1 = num;
                handler.sendMessage(msg);

                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }

        }).start();

    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacksAndMessages(null);

    }
}
