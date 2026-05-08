package com.pdm2.trabalho6.view;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.material.navigation.NavigationView;
import com.pdm2.trabalho6.R;
import com.pdm2.trabalho6.databinding.ActivityMainBinding;
import com.pdm2.trabalho6.helper.NotificationHelper;
import com.pdm2.trabalho6.helper.PermissaoNegadaDialogFragment;
import com.pdm2.trabalho6.model.Pessoa;
import com.pdm2.trabalho6.view.fragment.lista.ListaDePessoasFragment;
import com.pdm2.trabalho6.view.fragment.media.NomesIdadesFragment;
import com.pdm2.trabalho6.view.fragment.status.ImcFragment;
import com.pdm2.trabalho6.viewModel.SharedViewModel;

import java.util.Objects;

public class MainActivity extends AppCompatActivity {
    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private ActivityMainBinding binding;
    private SharedViewModel sharedViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        drawerLayout = binding.drawerLayout;
        navigationView = binding.navigationView;

        setSupportActionBar(binding.toolbar);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, binding.toolbar, R.string.navigation_drawer_abrir, R.string.navigation_drawer_fechar);

        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        sharedViewModel = new ViewModelProvider(this).get(SharedViewModel.class);

        NotificationHelper.criarCanalNotificacao(this);

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.POST_NOTIFICATIONS}, 102);
        }

        navigationView.setItemIconTintList(null);

        navigationView.setNavigationItemSelectedListener(menuItem -> {
            Fragment fragment = null;

            if (menuItem.getItemId() == R.id.nav_lista_pessoas) {
                fragment = new ListaDePessoasFragment();
            } else if (menuItem.getItemId() == R.id.nav_nomeIdade) {
                fragment = new NomesIdadesFragment();
            } else if (menuItem.getItemId() == R.id.nav_imc) {
                fragment = new ImcFragment();
            }

            if (fragment != null) {
                getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragmentContainer, fragment)
                        .commit();
            }

            drawerLayout.closeDrawers();
            return true;
        });

        if (savedInstanceState == null) {
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragmentContainer, new ListaDePessoasFragment())
                    .commit();
            navigationView.setCheckedItem(R.id.nav_lista_pessoas);
        }

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START);
                } else {
                    finish();
                }
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.appbar_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.nav_nomeIdade) {
            Intent intent = new Intent(this, MaiorMenorIdadeActivity.class);
            Pessoa pessoaMaisVelha = sharedViewModel.getPessoaMaisVelha();
            Pessoa pessoaMaisNova = sharedViewModel.getPessoaMaisNova();
            if (pessoaMaisVelha != null && pessoaMaisNova != null) {
                String idadeMaisVelha = String.valueOf(pessoaMaisVelha.getIdade());
                String idadeMaisNova = String.valueOf(pessoaMaisNova.getIdade());
                intent.putExtra("nomeMaisVelha", pessoaMaisVelha.getNome());
                intent.putExtra("idadeMaisVelha", idadeMaisVelha);
                intent.putExtra("nomeMaisNova", pessoaMaisNova.getNome());
                intent.putExtra("idadeMaisNova", idadeMaisNova);
                startActivity(intent);
                return true;
            }else{
                return false;
            }
        } else if (id == R.id.nav_imc) {
            Float mediaIMC = sharedViewModel.getMediaIMC().getValue();
            if (mediaIMC != null) {
                Intent intent = new Intent(this, MediaIMCActivity.class);
                String media = String.valueOf(mediaIMC);
                intent.putExtra("mediaIMC", media);
                startActivity(intent);
                return true;
            }else{
                return false;
            }
        }

        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == 102) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                NotificationHelper.criarCanalNotificacao(this);
                NotificationHelper.mostrarNotificacao(this);
            } else {
                new PermissaoNegadaDialogFragment().show(getSupportFragmentManager(), "permissao_negada");
            }
        }
    }
}