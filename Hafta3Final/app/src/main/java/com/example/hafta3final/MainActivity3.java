package com.example.hafta3final;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.hafta3final.databinding.ActivityMain3Binding;
import com.google.android.material.snackbar.Snackbar;

public class MainActivity3 extends AppCompatActivity {

    private ActivityMain3Binding bnd3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        bnd3 = ActivityMain3Binding.inflate(getLayoutInflater());
        setContentView(bnd3.getRoot());

        // toggle butonu için, listenerden sonra parantez içi default parametreler
        bnd3.toggleButton1.setOnCheckedChangeListener((buttonView, isChecked) ->{
            String durum = isChecked ? "Toggle: Açık" : "Toggle: Kapalı";
            Snackbar.make(bnd3.getRoot(), durum, Snackbar.LENGTH_LONG).show();
        });

        // switch butonu için
        bnd3.switch1.setOnCheckedChangeListener(((buttonView, isChecked) -> {
            String durum = isChecked ? "Switch: Açık" : "Switch: Kapalı";
            Snackbar.make(bnd3.getRoot(), durum, Snackbar.LENGTH_LONG).show();
        }));

        bnd3.button30.setOnClickListener(view ->{
            String toggleDurum = bnd3.toggleButton1.isChecked() ? "Açık" : "Kapalı";
            String switchDurum = bnd3.switch1.isChecked() ? "Açık" : "Kapalı";

            String mesaj = "Toggle " + toggleDurum + " | Switch: " + switchDurum;
            Snackbar.make(bnd3.getRoot(), mesaj, Snackbar.LENGTH_LONG).show();
        });

        bnd3.button31.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity3.this, MainActivity4.class);
            startActivity(intent);
        });

    }
}