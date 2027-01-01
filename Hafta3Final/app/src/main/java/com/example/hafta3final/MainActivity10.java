package com.example.hafta3final;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.hafta3final.databinding.ActivityMain10Binding;
import com.google.android.material.snackbar.Snackbar;

public class MainActivity10 extends AppCompatActivity {

    private ActivityMain10Binding bnd10;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        bnd10 = ActivityMain10Binding.inflate(getLayoutInflater());
        setContentView(bnd10.getRoot());

        bnd10.button9.setOnClickListener(v ->
                Snackbar.make(bnd10.getRoot(), "Basit bir Snackbar!", Snackbar.LENGTH_SHORT).show()
        );

        // aksiyon butonlu (tıklanabilir) ve özelleştirilmiş Snackbar
        bnd10.button10.setOnClickListener(v -> {
            Snackbar snackbar = Snackbar.make(bnd10.getRoot(), "Dosya silinsin mi?", Snackbar.LENGTH_LONG);

            snackbar.setAction("EVET", view ->
                    Snackbar.make(bnd10.getRoot(), "Dosya silindi!", Snackbar.LENGTH_SHORT).show()
            );
            snackbar.show();
        });

        bnd10.button101.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity10.this, MainActivity.class);
            startActivity(intent);
        });
    }
}