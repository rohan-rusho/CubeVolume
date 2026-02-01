package com.relocashw.ovilokingo;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private EditText editTextSide, editTextUnit;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textCubeVolumeResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextSide = findViewById(R.id.editTextSide);
        editTextUnit = findViewById(R.id.editTextUnit);
        btnCalculate = findViewById(R.id.btnCalculateCubeVolume);
        btnCopy = findViewById(R.id.btnCopyCubeVolume);
        btnShare = findViewById(R.id.btnShareCubeVolume);
        btnReset = findViewById(R.id.btnResetCubeVolume);
        resultCard = findViewById(R.id.resultCardCubeVolume);
        textCubeVolumeResult = findViewById(R.id.textCubeVolumeResult);

        resultCard.setVisibility(View.VISIBLE);
        textCubeVolumeResult.setText("Volume will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateCubeVolume();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateCubeVolume() {
        String sideStr = editTextSide.getText().toString().trim();
        String unitStr = editTextUnit.getText().toString().trim();

        if (sideStr.isEmpty() || unitStr.isEmpty()) {
            Toast.makeText(this, "Enter side length and unit.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double side = Double.parseDouble(sideStr);

            if (side < 0) {
                resultText = "Side length must be non-negative.";
            } else {
                double volume = Math.pow(side, 3);
                resultText = String.format("Cube volume: %.2f %s³\nSide: %.2f %s",
                        volume, unitStr, side, unitStr);
            }
            textCubeVolumeResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter a valid side length.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("CubeVolume Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextSide.setText("");
        editTextUnit.setText("");
        resultText = "";
        textCubeVolumeResult.setText("Volume will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}