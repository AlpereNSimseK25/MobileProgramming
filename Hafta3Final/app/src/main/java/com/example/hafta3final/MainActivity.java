package com.example.hafta3final;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.hafta3final.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding bnd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        bnd = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(bnd.getRoot());

        // plain text
        bnd.button1.setOnClickListener(view ->{
           String girelenMetin = bnd.plainText.getText().toString();
           bnd.textView1.setText(girelenMetin);
        });

        // snack bar olan main activity 2 ye geçiş
        bnd.button12.setOnClickListener(view ->{
            Intent intent = new Intent(MainActivity.this, MainActivity2.class);
            startActivity(intent);
        });



    }
}