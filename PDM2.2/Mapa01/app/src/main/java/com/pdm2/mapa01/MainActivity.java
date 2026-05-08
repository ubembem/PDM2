package com.pdm2.mapa01;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;

import org.osmdroid.config.Configuration;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;

public class MainActivity extends AppCompatActivity {
    private Button btMapa;
    private MapView mapView;
    private FrameLayout frameMapa;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btMapa = findViewById(R.id.btMapa);
        mapView = findViewById(R.id.mapaView);
        frameMapa = findViewById(R.id.frameMapa);

        Configuration.getInstance().setUserAgentValue(getPackageName());//obter a imagem do mapa

        btMapa.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                inicializarMapa();
            }
        });
    }

    private void inicializarMapa() {
        frameMapa.setVisibility(View.VISIBLE);
        GeoPoint palmas = new GeoPoint(-10.1844, -48.3336);
        mapView.getController().setZoom(13);
        mapView.getController().setCenter(palmas);//centralizar
        mapView.setMultiTouchControls(true);//habilitar gestos por toque
        Marker marker = new Marker(mapView);
        marker.setPosition(palmas);
        marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
        marker.setTitle("PALMAS-TO");
        marker.setIcon(getDrawable(org.osmdroid.library.R.drawable.ic_menu_compass));//colocar o icone
        mapView.getOverlays().add(marker);

    }
}