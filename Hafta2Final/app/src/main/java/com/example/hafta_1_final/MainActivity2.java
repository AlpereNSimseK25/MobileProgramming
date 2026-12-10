package com.example.hafta_1_final;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.hafta_1_final.databinding.ActivityMain2Binding;
import com.example.hafta_1_final.databinding.ActivityMainBinding;

public class MainActivity2 extends AppCompatActivity {

    private ActivityMain2Binding bnd2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        bnd2 = ActivityMain2Binding.inflate(getLayoutInflater());
        setContentView(bnd2.getRoot());

        bnd2.button2.setOnClickListener(view ->{
            Intent i2 = new Intent(MainActivity2.this, MainActivity3.class);
            startActivity(i2);
        });
    }
}