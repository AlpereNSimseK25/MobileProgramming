package com.example.hafta3final;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.hafta3final.databinding.ActivityMainBinding;
import com.google.android.material.snackbar.Snackbar;

public class MainActivity2 extends AppCompatActivity {

    private ActivityMainBinding bnd2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        bnd2 = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(bnd2.getRoot());

        // sayfa açılır açılmaz snack bar çıkar
        Snackbar.make(bnd2.getRoot(), "Snack Bar sayfasına geçildi !!!", Snackbar.LENGTH_LONG).show();



    }
}