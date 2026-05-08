package com.pdm2.navdrawer10022026.view;


import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.navigation.NavigationView;
import com.pdm2.navdrawer10022026.R;
import com.pdm2.navdrawer10022026.databinding.ActivityMainBinding;
import com.pdm2.navdrawer10022026.view.fragment.lista.ListaDeAlunosFragment;
import com.pdm2.navdrawer10022026.view.fragment.media.MediaFragment;
import com.pdm2.navdrawer10022026.view.fragment.status.StatusFragment;
import com.pdm2.navdrawer10022026.viewModel.SharedViewModel;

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

        sharedViewModel = new ViewModelProvider(this).get(SharedViewModel.class);

        navigationView.setItemIconTintList(null);

        navigationView.setNavigationItemSelectedListener(menuItem -> {
            Fragment fragment = null;

            if (menuItem.getItemId() == R.id.nav_lista_alunos) {
                fragment = new ListaDeAlunosFragment();
            } else if (menuItem.getItemId() == R.id.nav_status) {
                fragment = new StatusFragment();
            } else if (menuItem.getItemId() == R.id.nav_media) {
                fragment = new MediaFragment();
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
                    .replace(R.id.fragmentContainer, new ListaDeAlunosFragment())
                    .commit();
            navigationView.setCheckedItem(R.id.nav_lista_alunos);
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

        drawerLayout.openDrawer(GravityCompat.START);
    }
}