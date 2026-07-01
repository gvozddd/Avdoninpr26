package com.example.avdoninpz26;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private LinearLayout panelHome;
    private LinearLayout panelWallet;
    private LinearLayout panelTrack;
    private LinearLayout panelProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        panelHome    = findViewById(R.id.panelHome);
        panelWallet  = findViewById(R.id.panelWallet);
        panelTrack   = findViewById(R.id.panelTrack);
        panelProfile = findViewById(R.id.panelProfile);

        Button btnAddPayment = findViewById(R.id.btnAddPayment);
        btnAddPayment.setOnClickListener(v ->
                startActivity(new Intent(this, AddPaymentMethodActivity.class)));

        Button btnTrackPackage = findViewById(R.id.btnTrackPackage);
        btnTrackPackage.setOnClickListener(v ->
                startActivity(new Intent(this, TrackingPackageActivity.class)));

        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);
        bottomNav.setSelectedItemId(R.id.nav_wallet);

        bottomNav.setOnItemSelectedListener(item -> {
            hideAllPanels();
            int id = item.getItemId();
            if (id == R.id.nav_home)         panelHome.setVisibility(View.VISIBLE);
            else if (id == R.id.nav_wallet)  panelWallet.setVisibility(View.VISIBLE);
            else if (id == R.id.    nav_track)   panelTrack.setVisibility(View.VISIBLE);
            else if (id == R.id.nav_profile) panelProfile.setVisibility(View.VISIBLE);
            return true;
        });
    }

    private void hideAllPanels() {
        panelHome.setVisibility(View.GONE);
        panelWallet.setVisibility(View.GONE);
        panelTrack.setVisibility(View.GONE);
        panelProfile.setVisibility(View.GONE);
    }
}
