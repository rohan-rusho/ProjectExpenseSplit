package com.necf.app;


import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etTotalCost, etNumPeople;
    private Button btnCalculate, btnShare;
    private TextView tvResult;
    private String shareMessage = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etTotalCost = findViewById(R.id.etTotalCost);
        etNumPeople = findViewById(R.id.etNumPeople);
        btnCalculate = findViewById(R.id.btnCalculate);
        tvResult = findViewById(R.id.tvResult);

        // Add this in your XML right below tvResult!
        btnShare = findViewById(R.id.btnShare);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String costStr = etTotalCost.getText().toString().trim();
                String peopleStr = etNumPeople.getText().toString().trim();

                if (TextUtils.isEmpty(costStr) || TextUtils.isEmpty(peopleStr)) {
                    tvResult.setText("Please enter both values.");
                    btnShare.setVisibility(View.GONE);
                    return;
                }

                double totalCost;
                int numPeople;
                try {
                    totalCost = Double.parseDouble(costStr);
                    numPeople = Integer.parseInt(peopleStr);
                } catch (NumberFormatException e) {
                    tvResult.setText("Invalid entry. Please enter valid numbers.");
                    btnShare.setVisibility(View.GONE);
                    return;
                }

                if (numPeople <= 0) {
                    tvResult.setText("Number of people must be greater than 0.");
                    btnShare.setVisibility(View.GONE);
                    return;
                }

                double perPerson = totalCost / numPeople;
                String result = String.format("Each person pays: %.2f", perPerson);
                tvResult.setText(result);

                // Prepare share message and show share button
                shareMessage = "Project Cost: " + totalCost +
                        "\nPeople: " + numPeople +
                        "\nEach person pays: " + String.format("%.2f", perPerson);
                btnShare.setVisibility(View.VISIBLE);
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!shareMessage.isEmpty()) {
                    Intent sendIntent = new Intent();
                    sendIntent.setAction(Intent.ACTION_SEND);
                    sendIntent.putExtra(Intent.EXTRA_TEXT, shareMessage);
                    sendIntent.setType("text/plain");
                    startActivity(Intent.createChooser(sendIntent, "Share via"));
                }
            }
        });
    }
}