package com.example.hafta3final;

import android.content.Intent;
import android.os.Bundle;
import android.widget.PopupMenu;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.hafta3final.databinding.ActivityMain8Binding;
import com.google.android.material.snackbar.Snackbar;

public class MainActivity8 extends AppCompatActivity {

    private ActivityMain8Binding bnd8;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        bnd8 = ActivityMain8Binding.inflate(getLayoutInflater());
        setContentView(bnd8.getRoot());

        bnd8.button5.setOnClickListener(view -> {
            PopupMenu popup = new PopupMenu(this, bnd8.button5);

            popup.getMenuInflater().inflate(R.menu.popup_menu, popup.getMenu());

            popup.setOnMenuItemClickListener(item -> {
                int id = item.getItemId();
                if (id == R.id.i1){
                    Snackbar.make(bnd8.getRoot(), "Sil Seçildi", Snackbar.LENGTH_LONG).show();
                    return true;
                }
                else if (id == R.id.i2) {
                    Snackbar.make(bnd8.getRoot(), "Düzenle Seçildi", Snackbar.LENGTH_LONG).show();
                    return true;
                }
                else if (id == R.id.i3) {
                    Snackbar.make(bnd8.getRoot(), "Paylaş Seçildi", Snackbar.LENGTH_LONG).show();
                    return true;
                }
                return false;
            });
            popup.show();
        });
        bnd8.button6.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity8.this, MainActivity9.class);
            startActivity(intent);
        });
    }
}