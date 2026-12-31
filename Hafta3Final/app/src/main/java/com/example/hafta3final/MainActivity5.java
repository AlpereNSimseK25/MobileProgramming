package com.example.hafta3final;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.SeekBar;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.hafta3final.databinding.ActivityMain5Binding;
import com.google.android.material.snackbar.Snackbar;

public class MainActivity5 extends AppCompatActivity {

    private ActivityMain5Binding bnd5;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        bnd5 = ActivityMain5Binding.inflate(getLayoutInflater());
        setContentView(bnd5.getRoot());

        // seekbar kaydırıldıkça değeri anlık görmek için
        bnd5.seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                bnd5.textView50.setText("Değerlendirme: " + progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
                // dokunmaya başladığı
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                // dokunmyaı bitirdiği
            }
        });

        bnd5.button50.setOnClickListener(view -> {

            // progres bar ın görünürlük kontrolü
            if (bnd5.progressBar.getVisibility() == View.VISIBLE){
                bnd5.progressBar.setVisibility(View.VISIBLE);
            }
            else {
                bnd5.progressBar.setVisibility(View.VISIBLE);
            }

            float puan = bnd5.ratingBar.getRating();
            Snackbar.make(bnd5.getRoot(), "Verilen puan: " + puan, Snackbar.LENGTH_LONG).show();
        });

        bnd5.button3.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity5.this, MainActivity6.class);
            startActivity(intent);
        });







    }
}