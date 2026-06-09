package com.pdm2.videoviewetexttospeak;

import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import android.widget.VideoView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

public class SegundaActivity extends AppCompatActivity implements TextToSpeech.OnInitListener {

    private VideoView videoView;
    private Button buttonPlay,buttonPause, buttonStop;
    private Uri uri;
    private TextToSpeech textToSpeech;
    private String msg;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_segunda);
        String nome = getIntent().getStringExtra("nome");
        msg = nome+" seu vídeo está pronto";
        textToSpeech =  new TextToSpeech(SegundaActivity.this,this);
        videoView = findViewById(R.id.videoView);
        buttonPlay = findViewById(R.id.buttonPlay);
        buttonPause = findViewById(R.id.buttonPause);
        buttonStop = findViewById(R.id.buttonStop);
        uri = Uri
                .parse("android.resource://"+getPackageName()
                        +"/"+R.raw.video);
        videoView.setVideoURI(uri);
    }//onCreate

    public void click(View view) {
        if (view.getId() == R.id.buttonPlay) {
            int duracao = videoView.getDuration();
            Toast.makeText(SegundaActivity.this, "Tempo total: " + duracao, Toast.LENGTH_SHORT).show();
            videoView.start();
        }//if
        if(view.getId() == R.id.buttonPause){
            videoView.pause();
            int posicao = videoView.getCurrentPosition();
            Toast.makeText(SegundaActivity.this,"Tempo atual: "+posicao, Toast.LENGTH_SHORT).show();
        }
        if(view.getId() == R.id.buttonStop){
            videoView.stopPlayback();
            Toast.makeText(SegundaActivity.this,"Vídeo não pode ser mais reproduzido ", Toast.LENGTH_SHORT).show();
            finish();
        }
    }//method

    @Override
    public void onInit(int status) {
        if(status == TextToSpeech.SUCCESS){
            Locale locale = new Locale("pt","br");
            int result = textToSpeech.setLanguage(locale);
            if(result == TextToSpeech.LANG_MISSING_DATA ||
                    result == TextToSpeech.LANG_NOT_SUPPORTED){
                Log.e("problemasI","problemas com o idioma");
            }//
            else{
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP){
                    textToSpeech.speak(msg,TextToSpeech.QUEUE_FLUSH,null,null);
                }else{
                    textToSpeech.speak(msg,TextToSpeech.QUEUE_FLUSH,null);
                }
            }
        }//
        else{
            Log.e("problemasT","problemas com o textToSpeech");
        }

    }//listener
}//class

