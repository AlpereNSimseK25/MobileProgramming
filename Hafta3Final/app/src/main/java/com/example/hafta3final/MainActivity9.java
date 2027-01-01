package com.example.hafta3final;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.hafta3final.databinding.ActivityMain9Binding;
import com.google.android.material.snackbar.Snackbar;

public class MainActivity9 extends AppCompatActivity {

    private ActivityMain9Binding bnd9;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        bnd9 = ActivityMain9Binding.inflate(getLayoutInflater());
        setContentView(bnd9.getRoot());

        bnd9.button7.setOnClickListener(view -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Silme İşlemi Omayı");
            builder.setMessage("Bu dosyayı silmek istediğinize emin misiniz?");
            builder.setIcon(android.R.drawable.ic_dialog_alert);
            builder.setCancelable(false);

            builder.setPositiveButton("Evet", ((dialog, which) -> {
                Snackbar.make(bnd9.getRoot(), "Evet Seçildi", Snackbar.LENGTH_LONG).show();
            }));
            builder.setNegativeButton("Hayır", (dialog, which) -> {
                Snackbar.make(bnd9.getRoot(), "Hayır Seçildi", Snackbar.LENGTH_LONG).show();
            });
            builder.show();
        });
        bnd9.button8.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity9.this, MainActivity10.class);
            startActivity(intent);
        });
    }
}