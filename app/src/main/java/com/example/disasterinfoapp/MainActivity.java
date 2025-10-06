package com.example.disasterinfoapp;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {
    // It's good practice to declare views as private
    private Button btnTyphoon, btnHotlines, btnMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        btnTyphoon = findViewById(R.id.btnTyphoon);
        btnHotlines = findViewById(R.id.btnHotlines);
        btnMap = findViewById(R.id.btnMap);

        // Set listeners
        btnTyphoon.setOnClickListener(this);
        btnHotlines.setOnClickListener(this);
        btnMap.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        int viewId = v.getId();
        if (viewId == R.id.btnTyphoon) {
            openDetails(getTyphoonTips());
        } else if (viewId == R.id.btnHotlines) {
            startActivity(new Intent(this, HotlinesActivity.class));
        } else if (viewId == R.id.btnMap) {
            startActivity(new Intent(this, MapActivity.class));
        }
    }

    private void openDetails(String tips) {
        Intent intent = new Intent(this, DetailsActivity.class);
        intent.putExtra("TIPS", tips);
        startActivity(intent);
    }

    private String getTyphoonTips() {
        return "🌪️ Typhoon Safety Tips:\n\n" +
                "Before the typhoon:\n" +
                "• Prepare an emergency kit (food, water, flashlight, radio, batteries).\n" +
                "• Secure your home — close windows and doors tightly.\n" +
                "• Evacuate early if you live in flood-prone areas.\n\n" +
                "During the typhoon:\n" +
                "• Stay indoors and keep away from windows.\n" +
                "• Avoid going outside or crossing flooded areas.\n" +
                "• Monitor news and weather updates.\n\n" +
                "After the typhoon:\n" +
                "• Check surroundings for damage before leaving home.\n" +
                "• Avoid downed power lines.\n" +
                "• Help neighbors if possible and stay alert for announcements.";
    }
}
