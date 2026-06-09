package com.pdm2.abriroutrosapps;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private Button buttonGmail,buttonWA, buttonSMS;
    private EditText editNumero, editMensagem;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        buttonGmail = findViewById(R.id.buttonGmail);
        buttonWA = findViewById(R.id.buttonWA);
        buttonSMS = findViewById(R.id.buttonSms);
        editNumero = findViewById(R.id.editNumero);
        editMensagem = findViewById(R.id.editMensagem);
    }//onCreate


    public void clicar(View view) {
        if (view.getId() == R.id.buttonGmail) {
            String[] email = {"email@gmail.com"};
            String subject = "MyTitle";
            String text = "MyText";
            Intent intent = new Intent(Intent.ACTION_SENDTO);
            intent.setData(Uri.parse("mailto:"));
            intent.putExtra(Intent.EXTRA_EMAIL, email);
            intent.putExtra(Intent.EXTRA_SUBJECT, subject);
            intent.putExtra(Intent.EXTRA_TEXT, text);
            intent.setPackage("com.google.android.gm");
            try{
                startActivity(intent);
            }catch (ActivityNotFoundException e){
                Toast.makeText(this, "Gmail não instalado, abrindo Play Store", Toast.LENGTH_SHORT).show();
                Intent playStoreIntent = new Intent(Intent.ACTION_VIEW,
                        Uri.parse("https://play.google.com/store/apps/details?id=com.google.android.gm"));
                startActivity(playStoreIntent);
            }

        }//if

        if (view.getId() == R.id.buttonWA) {
            String texto = "Hello World";
            Intent intent = new Intent(Intent.ACTION_SEND);
            intent.setType("text/plain");
            intent.putExtra(Intent.EXTRA_TEXT, texto);
            intent.setPackage("com.whatsapp");

            try {
                startActivity(intent);
            } catch (ActivityNotFoundException e) {
                Toast.makeText(this,
                        "WhatsApp não instalado, abrindo Play Store", Toast.LENGTH_SHORT).show();
                Intent playStoreIntent = new Intent(Intent.ACTION_VIEW);
                playStoreIntent.setData(Uri
                        .parse("https://play.google.com/store/apps/details?id=com.whatsapp"));
                startActivity(playStoreIntent);
            }
        }//if

        if (view.getId() == R.id.buttonSms) {
            String numero = editNumero.getText().toString().trim();
            String mensagem = editMensagem.getText().toString().trim();

            if(!numero.isEmpty() && !mensagem.isEmpty()) {
                Uri uri = Uri.parse("smsto:" + numero);
                Intent intent = new Intent(Intent.ACTION_SENDTO, uri);
                //intent.setData(uri);
                intent.putExtra("sms_body", mensagem);
                startActivity(intent);
            }
        }//if

    }//method
}//class
