package com.example.hafta_1_final;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.hafta_1_final.databinding.ActivityMainBinding;
import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding bnd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        bnd = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(bnd.getRoot());

        bnd.button1in1.setOnClickListener(view ->{
            Snackbar.make(view, "Vizeden sonraki ikinci hafta.", Snackbar.LENGTH_LONG).show();
        });

        bnd.buttonSonuc.setOnClickListener(view ->{
            Müsteriler m1 = new Müsteriler("Alperen", 25);

            String bilgiMetni = m1.getIsim() + " İsimli kişinin yaşı: " + m1.getYas();
            bnd.textViewSonuc.setText(bilgiMetni);
        });

        bnd.button1.setOnClickListener(view ->{
            Intent i1 = new Intent(MainActivity.this, MainActivity2.class);
            startActivity(i1);
        });

    }
}