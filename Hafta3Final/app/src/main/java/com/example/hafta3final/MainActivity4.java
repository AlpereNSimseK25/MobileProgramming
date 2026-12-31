package com.example.hafta3final;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.hafta3final.databinding.ActivityMain4Binding;
import com.google.android.material.snackbar.Snackbar;

public class MainActivity4 extends AppCompatActivity {


    private ActivityMain4Binding bnd4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        bnd4 = ActivityMain4Binding.inflate(getLayoutInflater());
        setContentView(bnd4.getRoot());

        // radio butonlarının seçimi
        bnd4.radioGroup.setOnCheckedChangeListener((group, checkId) ->{
            if (checkId == R.id.radioButton3){
                Snackbar.make(bnd4.getRoot(), "Java seçildi", Snackbar.LENGTH_LONG).show();
            }
            else if (checkId == R.id.radioButton4) {
                Snackbar.make(bnd4.getRoot(), "Python seçildi", Snackbar.LENGTH_LONG).show();
            }
            else if (checkId == R.id.radioButton5) {
                Snackbar.make(bnd4.getRoot(), "Rust seçildi", Snackbar.LENGTH_LONG).show();
            }
        });

        // check box seçimi
        bnd4.checkBox1.setOnCheckedChangeListener(((buttonView, isChecked) -> {
            String durum = isChecked ? "Yazılım seçildi" : "Yazılım seçimi kaldırıldı";
            Snackbar.make(bnd4.getRoot(), durum, Snackbar.LENGTH_LONG).show();
        }));

        bnd4.checkBox2.setOnCheckedChangeListener(((buttonView, isChecked) -> {
            String durum = isChecked ? "Donanım seçildi" : "Donanım seçimi kaldırıldı";
            Snackbar.make(bnd4.getRoot(), durum, Snackbar.LENGTH_LONG).show();
        }));

        // sonuçları snackbar a yazma
        bnd4.button40.setOnClickListener(view ->{
            String radioDurum = "Seçim yok";
            if (bnd4.radioButton3.isChecked()){
                radioDurum = "java";
            }
            else if (bnd4.radioButton4.isChecked()){
                radioDurum = "Python";
            }
            else if (bnd4.radioButton5.isChecked()){
                radioDurum = "Rust";
            }

            String cb1 = bnd4.checkBox1.isChecked() ? "Yazılım seçili" : "Yazılım seçili değil";
            String cb2 = bnd4.checkBox2.isChecked() ? "Donanım seçili" : "Donanım seçili değil";

            String mesaj = "Radio: " + radioDurum + " | Check Box: " + cb1 + ", " + cb2;
            Snackbar.make(bnd4.getRoot(), mesaj, Snackbar.LENGTH_LONG).show();
        });

        bnd4.button41.setOnClickListener(view ->{
           Intent intent = new Intent(MainActivity4.this, MainActivity5.class);
           startActivity(intent);
        });

    }
}