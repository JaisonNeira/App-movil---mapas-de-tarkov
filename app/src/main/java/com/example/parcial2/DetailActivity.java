package com.example.parcial2;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.parcial2.clases.TarkovMap;
import com.squareup.picasso.Picasso;

import de.hdodenhof.circleimageview.CircleImageView;

public class DetailActivity extends AppCompatActivity {
    
    private CircleImageView imgMapDetail;
    private TextView tvMapNameDetail;
    private TextView tvEnvironmentDetail;
    private TextView tvDescriptionDetail;
    private TextView tvExtractionZonesDetail;
    private TextView tvLootZonesDetail;
    private TextView tvRiskLevelDetail;
    private TextView tvRecommendationsDetail;
    private Button btnLogout;
    private Button btnBack;

    private static final String PREF_NAME = "Main";
    private static final String KEY_USERNAME = "AppParaSacar50";
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);
        
        imgMapDetail = findViewById(R.id.imgMapDetail);
        tvMapNameDetail = findViewById(R.id.tvMapNameDetail);
        tvEnvironmentDetail = findViewById(R.id.tvEnvironmentDetail);
        tvDescriptionDetail = findViewById(R.id.tvDescriptionDetail);
        tvExtractionZonesDetail = findViewById(R.id.tvExtractionZonesDetail);
        tvLootZonesDetail = findViewById(R.id.tvLootZonesDetail);
        tvRiskLevelDetail = findViewById(R.id.tvRiskLevelDetail);
        tvRecommendationsDetail = findViewById(R.id.tvRecommendationsDetail);
        btnLogout = findViewById(R.id.btnLogout);
        btnBack = findViewById(R.id.btnBack);
        
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("map")) {
            TarkovMap map = (TarkovMap) intent.getSerializableExtra("map");
            
            if (map != null) {
                displayMapDetails(map);
            }
        }
        
        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                logout();
            }
        });
        
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
    
    private void displayMapDetails(TarkovMap map) {
        tvMapNameDetail.setText(map.getName());
        tvEnvironmentDetail.setText("Entorno: " + map.getEnvironment());
        tvDescriptionDetail.setText(map.getDescription());
        tvExtractionZonesDetail.setText("Zonas de extracción:\n" + map.getExtractionZones());
        tvLootZonesDetail.setText("Zonas de loot:\n" + map.getLootZones());
        tvRiskLevelDetail.setText("Nivel de riesgo: " + map.getRiskLevel());
        tvRecommendationsDetail.setText("Recomendaciones:\n" + map.getRecommendations());
        
        Picasso.get()
                .load(map.getImageUrl())
                .placeholder(R.drawable.ic_launcher_background)
                .error(R.drawable.ic_launcher_background)
                .into(imgMapDetail);
    }
    
    private void logout() {
        SharedPreferences prefs = getSharedPreferences(PREF_NAME, MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.remove(KEY_USERNAME);
        editor.apply();
        
        Intent intent = new Intent(DetailActivity.this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
