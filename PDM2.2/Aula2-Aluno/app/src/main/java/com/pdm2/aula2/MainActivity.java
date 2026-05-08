package com.pdm2.aula2;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.InputStream;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    private ListView listaAlunos;
    private ArrayAdapter<Aluno> adapter;
    private final String URL = "https://my-json-server.typicode.com/ubembem/DispositivosMoveis2/alunos";
    private List<Aluno> dadosBaixados = new ArrayList<>();
    private Button btVerificar;

    private ExecutorService executorService;
    private Handler mainHandler;
    private double idadeMediaDaTurma;
    private List<String> alunosAprovados = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        listaAlunos = findViewById(R.id.alunos);
        btVerificar = findViewById(R.id.btVerificar);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, new ArrayList<>());
        listaAlunos.setAdapter(adapter);

        //para obter uma thread única que vai rodar em background
        executorService = Executors.newSingleThreadExecutor();
        //passar os dados para a thread principal renderizar
        mainHandler = new Handler(Looper.getMainLooper());

        obterDados();

        btVerificar.setOnClickListener(v -> {
            Intent it = new Intent(MainActivity.this, ActivityAlunosAprovados.class);
            ProcessarAluno processar = new ProcessarAluno();
            idadeMediaDaTurma = processar.processarIdadeMedia(dadosBaixados);
            alunosAprovados = processar.processarAprovados(dadosBaixados);
            it.putExtra("idadeMedia", idadeMediaDaTurma);
            it.putStringArrayListExtra("alunosAprovados", new ArrayList<>(alunosAprovados));
            startActivity(it);
        });
    }//onCreate

    private void obterDados(){
        Toast.makeText(getApplicationContext(), "Download começando...", Toast.LENGTH_SHORT).show();

        executorService.execute(new Runnable() {
            @Override
            public void run() {//o trabalho para a thread
                try {
                    Conexao conexao = new Conexao();
                    InputStream inputStream = conexao.obterRespostaHTTP(URL);
                    Conversao conversao = new Conversao();
                    String textoJSON = conversao.converter(inputStream);
                    Log.i("JSON", "doInBackground: " + textoJSON);

                    if (textoJSON != null){
                        Gson gson = new Gson();
                        Type type = new TypeToken<List<Aluno>>() {}.getType();//um objeto
                        dadosBaixados = gson.fromJson(textoJSON, type);//processo de deserialização já direto na lista de alunos
                    }

//                    List<Aluno> alunosAprovados = new ArrayList<>();
//                    double media = 0;
                    //fazer a selecao de alunos aprovados aqui
//                    if(dadosBaixados != null){
//                        for(Aluno aluno : dadosBaixados){
//                            if(aluno.passou()){
//                                alunosAprovados.add(aluno);
//                            }
//                            media += aluno.getIdade();
//                        }
//                        idadeMediaDaTurma = media / dadosBaixados.size();
//                    }


                    mainHandler.post(new Runnable() {
                        @Override
                        public void run() {
                            if (!dadosBaixados.isEmpty()) {
                                adapter.clear();
                                adapter.addAll(dadosBaixados);
                                adapter.notifyDataSetChanged();
                                //mediaIdade.setText(String.valueOf(idadeMediaDaTurma));

                            } else {
                                Toast.makeText(getApplicationContext(), "Nenhum aluno aprovado ou erro no JSON", Toast.LENGTH_SHORT).show();
                            }
                        }
                    });
                }catch (final Exception e){
                    e.printStackTrace();
                    mainHandler.post(new Runnable() {
                        @Override
                        public void run() {
                            Toast.makeText(getApplicationContext(), "Erro ao baixar dados!", Toast.LENGTH_SHORT).show();
                        }
                    });
                }//catch
            }//método run
        });//método execute
    }//metodo obterDados
}