package com.example.hafta3final;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.hafta3final.databinding.ActivityMain5Binding;
import com.example.hafta3final.databinding.ActivityMain6Binding;

public class MainActivity6 extends AppCompatActivity {

    private ActivityMain6Binding bnd6;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        bnd6 = ActivityMain6Binding.inflate(getLayoutInflater());
        setContentView(bnd6.getRoot());

        String videoYolu = "android.resource://" + getPackageName() + "/" + R.raw.mercedes_w204;
        bnd6.videoView.setVideoURI(Uri.parse(videoYolu));

        bnd6.button.setOnClickListener(view ->{
            bnd6.videoView.start();
        });

        bnd6.button2.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity6.this, MainActivity7.class);
            startActivity(intent);
        });

    }
}