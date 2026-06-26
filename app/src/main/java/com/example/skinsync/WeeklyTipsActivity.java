package com.example.skinsync;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class WeeklyTipsActivity extends AppCompatActivity {

    TextView tvTitle, tvTips;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_weekly_tips);

        tvTitle = findViewById(R.id.tvTitle);
        tvTips = findViewById(R.id.tvTips);

        String skinType = getIntent().getStringExtra("skinType");
        String problem = getIntent().getStringExtra("problem");

        tvTitle.setText(
                skinType + " | " + problem + " Tips"
        );

        showTips(skinType, problem);
    }

    private void showTips(String skinType, String problem) {

        String tips = "";

        // OILY + ACNE
        if (skinType.equals("Oily Skin")
                && problem.equals("Acne")) {

            tips =
                    "🗓️ WEEKLY TIPS\n\n" +
                            "✔ Use clay mask once a week\n" +
                            "✔ Wash face twice daily\n" +
                            "✔ Use oil-free skincare\n" +
                            "✔ Drink more water\n\n" +
                            "❌ Avoid junk & oily food\n" +
                            "❌ Do not touch acne frequently";
        }

        // DRY + ACNE
        else if (skinType.equals("Dry Skin")
                && problem.equals("Acne")) {

            tips =
                    "🗓️ WEEKLY TIPS\n\n" +
                            "✔ Use gentle cleanser\n" +
                            "✔ Apply moisturizer regularly\n" +
                            "✔ Use hydrating serum\n\n" +
                            "❌ Avoid harsh face wash\n" +
                            "❌ Avoid alcohol-based products";
        }

        // OILY + DARK SPOTS
        else if (skinType.equals("Oily Skin")
                && problem.equals("Dark Spots")) {

            tips =
                    "🗓️ WEEKLY TIPS\n\n" +
                            "✔ Apply Vitamin C serum\n" +
                            "✔ Use sunscreen daily\n" +
                            "✔ Exfoliate once weekly\n\n" +
                            "❌ Avoid direct sunlight\n" +
                            "❌ Avoid squeezing pimples";
        }

        // DRY + DARK SPOTS
        else if (skinType.equals("Dry Skin")
                && problem.equals("Dark Spots")) {

            tips =
                    "🗓️ WEEKLY TIPS\n\n" +
                            "✔ Use nourishing cream\n" +
                            "✔ Apply hydrating face pack\n" +
                            "✔ Use SPF sunscreen\n\n" +
                            "❌ Avoid dry environments\n" +
                            "❌ Do not skip moisturizer";
        }

        // COMBINATION + DRYNESS
        else if (skinType.equals("Combination Skin")
                && problem.equals("Dryness")) {

            tips =
                    "🗓️ WEEKLY TIPS\n\n" +
                            "✔ Use balanced skincare\n" +
                            "✔ Apply lightweight moisturizer\n" +
                            "✔ Drink enough water\n\n" +
                            "❌ Avoid hot water\n" +
                            "❌ Avoid harsh soaps";
        }

        // DEFAULT
        else {

            tips =
                    "🗓️ GENERAL SKINCARE TIPS\n\n" +
                            "✔ Wash face regularly\n" +
                            "✔ Use moisturizer daily\n" +
                            "✔ Apply sunscreen\n" +
                            "✔ Stay hydrated\n\n" +
                            "❌ Avoid stress\n" +
                            "❌ Avoid sleeping with makeup";
        }

        tvTips.setText(tips);
    }
}