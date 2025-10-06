package com.example.disasterinfoapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class HotlinesActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hotlines);

        TextView tvHotlines = findViewById(R.id.tvHotlines);
        tvHotlines.setText("📞 Emergency Hotlines:\n\n" +
                "911 — Emergency Hotline\n" +
                "143 — Red Cross\n" +
                "Local Fire / Police Station");
    }
}
