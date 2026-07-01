package com.example.avdoninpz26;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;
import org.osmdroid.views.overlay.Polyline;

import java.util.Arrays;
import java.util.List;

public class TrackingPackageActivity extends AppCompatActivity {

    private MapView mapView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Configuration.getInstance().setUserAgentValue("com.example.pr26mihal");

        setContentView(R.layout.activity_tracking_package);

        mapView = findViewById(R.id.mapView);
        mapView.setTileSource(TileSourceFactory.MAPNIK);
        mapView.setMultiTouchControls(true);

        // Novosibirsk coordinates: starting warehouse → Akademgorodok
        List<GeoPoint> routePoints = Arrays.asList(
                new GeoPoint(54.9784, 82.8974),
                new GeoPoint(54.9830, 82.9100),
                new GeoPoint(54.9900, 82.9250),
                new GeoPoint(54.9980, 82.9400),
                new GeoPoint(55.0100, 82.9520),
                new GeoPoint(55.0150, 82.9600)
        );

        mapView.getController().setZoom(12.5);
        mapView.getController().setCenter(routePoints.get(2));

        // Route polyline
        Polyline route = new Polyline();
        route.setPoints(routePoints);
        route.getOutlinePaint().setColor(Color.parseColor("#FF6B35"));
        route.getOutlinePaint().setStrokeWidth(12f);
        route.getOutlinePaint().setAntiAlias(true);
        mapView.getOverlays().add(route);

        // Start marker
        Marker startMarker = new Marker(mapView);
        startMarker.setPosition(routePoints.get(0));
        startMarker.setTitle("Склад отправления");
        startMarker.setIcon(ContextCompat.getDrawable(this, R.drawable.ic_package));
        startMarker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
        mapView.getOverlays().add(startMarker);

        // End marker
        Marker endMarker = new Marker(mapView);
        endMarker.setPosition(routePoints.get(routePoints.size() - 1));
        endMarker.setTitle("Адрес доставки");
        endMarker.setIcon(ContextCompat.getDrawable(this, R.drawable.ic_track));
        endMarker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
        mapView.getOverlays().add(endMarker);

        mapView.invalidate();

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        Button btnViewDelivery = findViewById(R.id.btnViewDelivery);
        btnViewDelivery.setOnClickListener(v ->
                startActivity(new Intent(this, DeliverySuccessfulActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        mapView.onResume();
    }

    @Override
    protected void onPause() {
        super.onPause();
        mapView.onPause();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        mapView.onDetach();
    }
}
