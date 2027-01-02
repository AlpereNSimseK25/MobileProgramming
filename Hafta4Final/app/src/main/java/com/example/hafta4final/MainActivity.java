package com.example.hafta4final;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.hafta4final.databinding.ActivityMainBinding;
import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding bnd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        bnd = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(bnd.getRoot());

        bnd.floatingActionButton.setOnClickListener(view -> {
            String giris = bnd.etAdSoyad.getText().toString().trim();

            if (giris.isEmpty()){
                bnd.textInputLayout.setError("Bu alanı boş bırakamazsınız !!!");
            }
            else {
                bnd.textInputLayout.setError(null);
                Snackbar.make(bnd.getRoot(), "Girilen: " + giris, Snackbar.LENGTH_LONG).show();
            }
        });
    }
}