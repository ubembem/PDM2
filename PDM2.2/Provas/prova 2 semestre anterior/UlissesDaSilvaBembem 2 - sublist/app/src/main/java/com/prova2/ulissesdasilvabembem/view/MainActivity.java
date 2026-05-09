package com.prova2.ulissesdasilvabembem.view;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Menu;
import android.widget.Toast;
import com.google.android.material.navigation.NavigationView;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.google.gson.Gson;
import com.prova2.ulissesdasilvabembem.banco.PersonagemBanco;
import com.prova2.ulissesdasilvabembem.model.Dados;
import com.prova2.ulissesdasilvabembem.model.Personagem;
import com.prova2.ulissesdasilvabembem.R;
import com.prova2.ulissesdasilvabembem.databinding.ActivityMainBinding;
import com.prova2.ulissesdasilvabembem.obterDados.Conexao;
import com.prova2.ulissesdasilvabembem.obterDados.Conversao;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {
    private AppBarConfiguration mAppBarConfiguration;
    private ActivityMainBinding binding;
    private final String URL = "https://api.disneyapi.dev/character";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        setSupportActionBar(binding.appBarMain.toolbar);

        DrawerLayout drawer = binding.drawerLayout;
        NavigationView navigationView = binding.navView;
        // Passing each menu ID as a set of Ids because each
        // menu should be considered as top level destinations.
        mAppBarConfiguration = new AppBarConfiguration.Builder(
                R.id.nav_home, R.id.nav_new_list, R.id.nav_sublista, R.id.nav_jogar, R.id.nav_resultado)
                .setOpenableLayout(drawer)
                .build();
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        NavigationUI.setupActionBarWithNavController(this, navController, mAppBarConfiguration);
        NavigationUI.setupWithNavController(navigationView, navController);

        obterDados();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.main, menu);
        return true;
    }

    @Override
    public boolean onSupportNavigateUp() {
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        return NavigationUI.navigateUp(navController, mAppBarConfiguration)
                || super.onSupportNavigateUp();
    }

    private void obterDados() {
        PersonagemBanco pb = new PersonagemBanco(getApplication());
        Toast.makeText(getApplicationContext(), "Download começando...", Toast.LENGTH_SHORT).show();
        try (ExecutorService executorService = Executors.newSingleThreadExecutor()) {
            Handler mainHandler = new Handler(Looper.getMainLooper());

            executorService.execute(() -> {
                try {
                    Conexao conexao = new Conexao();
                    String json = new Conversao().converter(conexao.obterRespostaHTTP(URL));

                    if (json != null) {
                        Dados dadosObjeto = new Gson().fromJson(json, Dados.class);
                        List<Personagem> personagensApi = dadosObjeto.getPersonagem();

                        pb.salvarNoBanco(personagensApi);

                        mainHandler.post(() -> {
                            Toast.makeText(this, "Dados sincronizados!", Toast.LENGTH_SHORT).show();
                        });
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
        }
    }
}