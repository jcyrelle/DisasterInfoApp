package com.example.disasterinfoapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class DetailsActivity extends AppCompatActivity {

    TextView tvTips;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        tvTips = findViewById(R.id.tvTips);

        // Define the safety tips directly in this activity
        String typhoonSafetyTips = getTyphoonTips();

        // Set the text of the TextView to display the tips
        tvTips.setText(typhoonSafetyTips);
    }

    /**
     * Creates and returns a formatted string of typhoon safety tips.
     * @return A string containing the safety tips.
     */
    private String getTyphoonTips() {
        return "🌪️ Typhoon Safety Tips:\n\n" +
                "BEFORE THE TYPHOON:\n" +
                "• Prepare an emergency kit with food, water, a flashlight, a first-aid kit, and batteries.\n" +
                "• Secure your home. Board up windows and trim trees that could fall on your house.\n" +
                "• Bring lightweight objects like outdoor furniture and potted plants inside.\n" +
                "• If you live in a low-lying or coastal area, evacuate to higher ground immediately upon advice from local officials.\n" +
                "• Ensure your vehicles have a full tank of gas.\n\n" +

                "DURING THE TYPHOON:\n" +
                "• Stay indoors and keep away from windows and glass doors.\n" +
                "• Monitor weather updates through a battery-powered radio or television.\n" +
                "• Do not use your phone unless it is an emergency to keep lines open.\n" +
                "• If flooding occurs inside your home, turn off the main power switch.\n\n" +

                "AFTER THE TYPHOON:\n" +
                "• Stay inside until local authorities declare it is safe to go out.\n" +
                "• Check your home for any damage.\n" +
                "• Stay away from downed power lines and report them to the power company.\n" +
                "• Do not walk or drive through flooded areas. Floodwater can be deeper than it appears and may be contaminated.";
    }
}
