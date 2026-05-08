package com.pdm2.mapaaula2;

import android.Manifest;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import org.osmdroid.config.Configuration;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;

public class MainActivity extends AppCompatActivity {
    private MapView mapView;
    private FrameLayout mapContainer;
    private TextView txtCoordenadas;
    private Marker marker;
    private static final int REQUEST_CODE = 101;
    private LocationManager locationManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(  this);
        setContentView(R.layout.activity_main);
        Configuration.getInstance().setUserAgentValue(getPackageName());
        mapContainer = findViewById(R.id.mapContainer);
        txtCoordenadas = findViewById(R.id.txtCoordenadas);
        mapView = findViewById(R.id.mapView);
        solicitarPermissao(new String[]{Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION});

    }

    private void solicitarPermissao(String[] permissions){
        for (String permission : permissions) {
            if (ContextCompat.checkSelfPermission(this, permission) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, permissions, REQUEST_CODE);
                return;
            }
        }
        inicializarLocalizacaoTempoReal();
    }

    private void inicializarLocalizacaoTempoReal() {
        locationManager = (LocationManager) getSystemService(LOCATION_SERVICE);
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(
                this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            return;
        }
        Location last = locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER);
        if (last != null) {
            inicializarMapa(last);
        }

        locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER, 5000, 10, new LocationListener() {
            @Override
            public void onLocationChanged(@NonNull Location location) {
                //fica fazendo a atualizaçao da localização
//                GeoPoint positionUpdate = new GeoPoint(location.getLatitude(), location.getLongitude());
//                marker.setPosition(positionUpdate);
//                mapView.getController().animateTo(positionUpdate);
//                txtCoordenadas.setText("Coordenadas: Latitude: " + positionUpdate.getLatitude() + "\nLongitude: " + positionUpdate.getLongitude());
                inicializarMapa(location);
//                locationManager.removeUpdates(this);//remove a atualização
            }
        });
    }

    private void inicializarMapa(Location location) {
        if (mapView != null) {
            mapView.setMultiTouchControls(true);
            mapView.getController().setZoom(16.0);
            GeoPoint localizacaoEmTempoReal = new GeoPoint(location.getLatitude(), location.getLongitude());
            mapView.getController().setCenter(localizacaoEmTempoReal);
            marker = new Marker(mapView);
            marker.setPosition(localizacaoEmTempoReal);
            marker.setTitle("Localizaação");
            marker.setIcon(ContextCompat.getDrawable(this, R.mipmap.ic_mapa));
            marker.setDraggable(true);
            marker.setOnMarkerDragListener(new Marker.OnMarkerDragListener() {
                @Override
                public void onMarkerDragStart(Marker marker) {
                    //método chamado no início do arrasto
//                    txtCoordenadas.setText("Arrastando marcador");

                }
                @Override
                public void onMarkerDrag(Marker marker) {
                    //método chamado durante o arrasto
                    GeoPoint geoPoint = marker.getPosition();
                    txtCoordenadas.setText("Latitude: " + geoPoint.getLatitude() + "\nLongitude: " + geoPoint.getLongitude());
                }
                @Override
                public void onMarkerDragEnd(Marker marker) {
                    //método no final do arrasto
                    GeoPoint geoPoint = marker.getPosition();
                    txtCoordenadas.setText("Latitude: " + geoPoint.getLatitude() + "\nLongitude: " + geoPoint.getLongitude());
                    mapView.getController().setCenter(geoPoint);
                }
            });

            mapView.getOverlays().add(marker);
            mapContainer.setVisibility(View.VISIBLE);
        }//if
    }//metodoInicializarMapa

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
            if (requestCode == REQUEST_CODE) {
                boolean permitido = true;
                for (int resultado : grantResults){
                    if (resultado != PackageManager.PERMISSION_GRANTED){
                        permitido = false;
                        break;
                    }
                }
                if (permitido){
                    inicializarLocalizacaoTempoReal();
                }else{
                    mapContainer.setVisibility(View.GONE);
                    Toast.makeText(this, "Permissão necessária ...", Toast.LENGTH_SHORT).show();
                }

            }else{
                Toast.makeText(this, "algo errado ...", Toast.LENGTH_SHORT).show();
            }
    }
}//class