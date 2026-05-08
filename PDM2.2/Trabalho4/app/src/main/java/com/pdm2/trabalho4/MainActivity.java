package com.pdm2.trabalho4;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import com.google.android.material.navigation.NavigationView;
import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.appcompat.app.AppCompatActivity;
import com.pdm2.trabalho4.databinding.ActivityMainBinding;
import com.pdm2.trabalho4.ui.reflow.ReflowFragment;
import com.pdm2.trabalho4.ui.slideshow.SlideshowFragment;
import com.pdm2.trabalho4.ui.transform.TransformFragment;

public class MainActivity extends AppCompatActivity {
    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        drawerLayout = binding.drawerLayout;
        navigationView = binding.navView;
        drawerLayout.openDrawer(GravityCompat.START);
        navigationView.setItemIconTintList(null);
        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
                Fragment fragment = null;
                int id = menuItem.getItemId();
                if(id == R.id.recyclerview_transform){
                    fragment = new TransformFragment();
                }
                if(id == R.id.nav_reflow){
                    fragment = new ReflowFragment();
                }
                if(id == R.id.nav_slideshow) {
                    fragment = new SlideshowFragment();
                }

                if(fragment != null) {
                    getSupportFragmentManager()
                            .beginTransaction()
                            .replace(R.id.recyclerview_transform, fragment)
                            .commit();
                }

                drawerLayout.closeDrawers();
                return true;
            }
        });

        if(savedInstanceState == null){
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.recyclerview_transform, new TransformFragment())
                    .commit();
        }

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {

            @Override
            public void handleOnBackPressed() {
                if(drawerLayout.isDrawerOpen(GravityCompat.START)){
                    drawerLayout.closeDrawer(GravityCompat.START);
                }else{
                    finish();
                }
            }
        });
    }
}