package com.pdm2.mapaaula2.view;

import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.pdm2.mapaaula2.R;
import com.pdm2.mapaaula2.helper.NotificationHelper;
import com.pdm2.mapaaula2.helper.PermissionHelper;
import com.pdm2.mapaaula2.helper.PermissaoNegadaDialogFragment;
import org.osmdroid.config.Configuration;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;

public class MainActivity extends AppCompatActivity {
    private MapView mapa;
    private FrameLayout mapaContainer;
    private TextView txtCoordenadas;
    private TextView txtCoordenadasAtual;
    private FloatingActionButton fabNovoMarcador;
    private Marker marcadorUsuario;
    private LocationManager locationManager;
    private boolean marcadorSalvo = false;
    private static final GeoPoint PRACA_GIRASSOIS = new GeoPoint(-10.184583, -48.333694);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Configuration.getInstance().setUserAgentValue(getPackageName());
        setContentView(R.layout.activity_main);
        mapaContainer = findViewById(R.id.mapContainer);
        txtCoordenadas = findViewById(R.id.txtCoordenadas);
        txtCoordenadasAtual = findViewById(R.id.txtCoordenadasAtual);
        fabNovoMarcador = findViewById(R.id.fabNovoMarcador);
        mapa = findViewById(R.id.mapView);
        configurarFab();

        if (PermissionHelper.temPermissao(this)) {
            NotificationHelper.criarCanalNotificacao(this);
            inicializarLocalizacaoTempoReal();
        } else {
            PermissionHelper.solicitarPermissao(this);
        }
    }

    private void configurarFab() {
        fabNovoMarcador.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                criarNovoMarcador();
            }
        });
    }

    private void inicializarLocalizacaoTempoReal() {
        locationManager = (LocationManager) getSystemService(LOCATION_SERVICE);

        if (ContextCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            return;
        }

        Location last = locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER);
        if (last != null) {
            inicializarMapa(new GeoPoint(last.getLatitude(), last.getLongitude()));
        } else {
            inicializarMapa(PRACA_GIRASSOIS);
        }

        locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER, 5000, 10, locationListener);
    }

    private final LocationListener locationListener = new LocationListener() {
        @Override
        public void onLocationChanged(@NonNull Location location) {
            GeoPoint geo = new GeoPoint(location.getLatitude(), location.getLongitude());

            atualizarMarcadorUsuario(geo);

            txtCoordenadas.setText("Latitude: " + geo.getLatitude() + "\nLongitude: " + geo.getLongitude());

            if (marcadorSalvo) {
                txtCoordenadasAtual.setText("Localização em tempo real:\nLatitude: "
                        + geo.getLatitude() + "\nLongitude: " + geo.getLongitude());
                txtCoordenadasAtual.setVisibility(View.VISIBLE);
            }
        }

        @Override
        public void onProviderEnabled(@NonNull String provider) {
            Toast.makeText(MainActivity.this, "GPS Ativado!", Toast.LENGTH_SHORT).show();
        }

        @Override
        public void onProviderDisabled(@NonNull String provider) {
            Toast.makeText(MainActivity.this, "GPS desativado! Ative o GPS.", Toast.LENGTH_LONG).show();
        }
    };

    private void inicializarMapa(GeoPoint pontoInicial) {
        mapa.setMultiTouchControls(true);
        mapa.getController().setZoom(17.0);
        mapa.getController().setCenter(PRACA_GIRASSOIS);

        Marker praçaMarker = new Marker(mapa);
        praçaMarker.setPosition(PRACA_GIRASSOIS);
        praçaMarker.setTitle("Praça dos Girassóis - Palmas-TO");
        praçaMarker.setIcon(ContextCompat.getDrawable(this, R.drawable.girassol));
        praçaMarker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
        mapa.getOverlays().add(praçaMarker);

        if (marcadorUsuario == null) {
            marcadorUsuario = new Marker(mapa);
            marcadorUsuario.setTitle("Sua posição atual");
            marcadorUsuario.setIcon(ContextCompat.getDrawable(this, android.R.drawable.ic_menu_mylocation));
            marcadorUsuario.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
            marcadorUsuario.setDraggable(true);
            configurarDragListener(marcadorUsuario);
            configurarClickListener(marcadorUsuario);
            mapa.getOverlays().add(marcadorUsuario);
        }

        marcadorUsuario.setPosition(PRACA_GIRASSOIS);
        mapaContainer.setVisibility(View.VISIBLE);
        mapa.invalidate();
    }

    private void atualizarMarcadorUsuario(GeoPoint geoPoint) {
        if (marcadorUsuario != null) {
            marcadorUsuario.setPosition(geoPoint);
            mapa.getController().animateTo(geoPoint);
        }
    }

    private void configurarDragListener(Marker marker) {
        marker.setOnMarkerDragListener(new Marker.OnMarkerDragListener() {
            @Override public void onMarkerDragStart(Marker marker) {}
            @Override public void onMarkerDrag(Marker marker) {
                GeoPoint geo = marker.getPosition();
                txtCoordenadas.setText("Latitude: " + geo.getLatitude() + "\nLongitude: " + geo.getLongitude());
            }
            @Override public void onMarkerDragEnd(Marker marker) {
                GeoPoint geo = marker.getPosition();
                txtCoordenadas.setText("Latitude: " + geo.getLatitude() + "\nLongitude: " + geo.getLongitude());
            }
        });
    }

    private void configurarClickListener(Marker marker) {
        marker.setOnMarkerClickListener(new Marker.OnMarkerClickListener() {
            @Override
            public boolean onMarkerClick(Marker marker, MapView mapView) {
                GeoPoint pos = marker.getPosition();
                Toast.makeText(MainActivity.this,
                        "Localização atual:\nLat: " + pos.getLatitude() + "\nLon: " + pos.getLongitude(),
                        Toast.LENGTH_LONG).show();
                return true;
            }
        });
    }

    private void criarNovoMarcador() {
        if (marcadorUsuario == null) {
            Toast.makeText(this, "Aguarde a localização...", Toast.LENGTH_SHORT).show();
            return;
        }

        marcadorSalvo = true;
        GeoPoint posicaoAtual = marcadorUsuario.getPosition();
        Marker marcadorFixo = new Marker(mapa);
        marcadorFixo.setPosition(posicaoAtual);
        marcadorFixo.setTitle("Marcador salvo");
        marcadorFixo.setIcon(ContextCompat.getDrawable(this, android.R.drawable.ic_dialog_map));
        marcadorFixo.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);

        mapa.getOverlays().add(marcadorFixo);
        mapa.invalidate();
        txtCoordenadasAtual.setText("Localização em tempo real:\nLatitude: "
                + posicaoAtual.getLatitude() + "\nLongitude: " + posicaoAtual.getLongitude());
        txtCoordenadasAtual.setVisibility(View.VISIBLE);

        Toast.makeText(this, "Novo marcador criado!", Toast.LENGTH_SHORT).show();
        NotificationHelper.mostrarNotificacao(this, "Novo Marcador",
                "Lat: " + posicaoAtual.getLatitude() + " | Lon: " + posicaoAtual.getLongitude());
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == PermissionHelper.REQUEST_CODE) {
            boolean todasPermitidas = true;
            for (int res : grantResults) {
                if (res != PackageManager.PERMISSION_GRANTED) {
                    todasPermitidas = false;
                    break;
                }
            }

            if (todasPermitidas) {
                NotificationHelper.criarCanalNotificacao(this);
                inicializarLocalizacaoTempoReal();
            } else {
                new PermissaoNegadaDialogFragment().show(getSupportFragmentManager(), "permissao_dialog");
            }
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (locationManager != null) {
            locationManager.removeUpdates(locationListener);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (locationManager != null && PermissionHelper.temPermissao(this)) {
            inicializarLocalizacaoTempoReal();
        }
    }
}