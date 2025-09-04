package edu.pmdm.fishingplanetwiki;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;


public class FishDetailActivity extends AppCompatActivity {
    ImageView fishImage;
    TextView fishName, fishLatin, fishDescription, hooksText, tacticsText, sizeText, priceText, wikiLink,titlelures;
    LinearLayout luresContainer, baitsContainer, locationsContainer;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_fish_detail);

        // Referencias a los elementos del XML
        fishImage = findViewById(R.id.fishImage);
        fishName = findViewById(R.id.fishName);
        fishLatin = findViewById(R.id.fishLatin);
        fishDescription = findViewById(R.id.fishDescription);
        hooksText = findViewById(R.id.hooksText);
        tacticsText = findViewById(R.id.tacticsText);
        sizeText = findViewById(R.id.sizeText);
        priceText = findViewById(R.id.priceText);
        wikiLink = findViewById(R.id.wikiLink);
        titlelures = findViewById(R.id.titleLures);

        luresContainer = findViewById(R.id.luresContainer);
        baitsContainer = findViewById(R.id.baitsContainer);
        locationsContainer = findViewById(R.id.locationsContainer);

        // Recibir el objeto Fish desde el intent
        String fishJson = getIntent().getStringExtra("fish");
        if (fishJson != null) {
            Gson gson = new Gson();
            Fish fish = gson.fromJson(fishJson, Fish.class);

            // Mostrar nombre, imagen y descripción
            fishName.setText(fish.getName());
            fishLatin.setText(fish.getLatinName());
            fishDescription.setText(fish.getDescription());

            int imgId = getResources().getIdentifier(fish.getImage(), "drawable", getPackageName());
            if (imgId != 0) fishImage.setImageResource(imgId);
            // Mostrar señuelos si existen
            if (fish.getPreferredLures() != null) {
                for (Bait lure : fish.getPreferredLures()) {
                    TextView t = new TextView(this);
                    t.setText("- " + lure.getName());
                    luresContainer.addView(t);
                }
            }else{
                //Si no hay señuelos ocultamos titulo y contenedor
                titlelures.setVisibility(View.GONE);
                luresContainer.setVisibility(View.GONE);
            }

            // Mostrar cebos si existen
            if (fish.getPreferredBaits() != null) {
                for (Bait bait : fish.getPreferredBaits()) {
                    TextView t = new TextView(this);
                    t.setText("- " + bait.getName());
                    baitsContainer.addView(t);
                }
            }

            // Mostrar ubicaciones
            if (fish.getLocations() != null) {
                for (Location loc : fish.getLocations()) {
                    TextView t = new TextView(this);
                    t.setText("📍 " + loc.getName());
                    locationsContainer.addView(t);
                }
            }

            // Mostrar métodos de pesca
            if (fish.getFishingMethods() != null) {
                hooksText.setText("Anzuelos: " + fish.getFishingMethods().getRecommendedHooks());
                if (fish.getFishingMethods().getTactics() != null)
                    tacticsText.setText("Táctica: " + fish.getFishingMethods().getTactics());
            }

            // Mostrar tamaños
            if (fish.getSizes() != null) {
                StringBuilder sb = new StringBuilder();
                if (fish.getSizes().getYoung() != null) sb.append("Joven: ").append(fish.getSizes().getYoung()).append("\n");
                if (fish.getSizes().getCommon() != null) sb.append("Común: ").append(fish.getSizes().getCommon()).append("\n");
                if (fish.getSizes().getTrophy() != null) sb.append("Trofeo: ").append(fish.getSizes().getTrophy()).append("\n");
                if (fish.getSizes().getUnique() != null) sb.append("Único: ").append(fish.getSizes().getUnique());
                sizeText.setText(sb.toString());
            }

            // Mostrar precios
            if (fish.getPrices() != null) {
                StringBuilder sb = new StringBuilder();
                if (fish.getPrices().getYoung() != null) sb.append("Joven: ").append(fish.getPrices().getYoung()).append(" 🪙\n");
                if (fish.getPrices().getCommon() != null) sb.append("Común: ").append(fish.getPrices().getCommon()).append(" 🪙\n");
                if (fish.getPrices().getTrophy() != null) sb.append("Trofeo: ").append(fish.getPrices().getTrophy()).append(" 🪙\n");
                if (fish.getPrices().getUnique() != null) sb.append("Único: ").append(fish.getPrices().getUnique()).append(" 🪙");
                priceText.setText(sb.toString());
            }

            // Mostrar link a la wiki
            wikiLink.setText(fish.getWikiUrl());
        }
    }
}