package com.example.hafta3final;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.hafta3final.databinding.ActivityMain2Binding;
import com.example.hafta3final.databinding.ActivityMainBinding;
import com.google.android.material.snackbar.Snackbar;

public class MainActivity2 extends AppCompatActivity {

    private ActivityMain2Binding bnd2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        bnd2 = ActivityMain2Binding.inflate(getLayoutInflater());
        setContentView(bnd2.getRoot());

        // sayfa açılır açılmaz snack bar çıkar
        Snackbar.make(bnd2.getRoot(), "Snack Bar sayfasına geçildi !!!", Snackbar.LENGTH_LONG).show();

        // plain text ile giriş alıp snack bar a yazar
        bnd2.button20.setOnClickListener(view ->{
           String sbMetin = bnd2.plaintext20.getText().toString();
           Snackbar.make(bnd2.getRoot(), sbMetin, Snackbar.LENGTH_LONG ).show();
        });

        bnd2.button21.setOnClickListener(view ->{
            Intent intent = new Intent(MainActivity2.this, MainActivity3.class);
            startActivity(intent);
        });



    }
}