package com.example.hafta3final;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.hafta3final.databinding.ActivityMain7Binding;
import com.google.android.material.snackbar.Snackbar;

public class MainActivity7 extends AppCompatActivity {

    private ActivityMain7Binding bnd7;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        bnd7 = ActivityMain7Binding.inflate(getLayoutInflater());
        setContentView(bnd7.getRoot());

        String[] diller = {"Java", "Python", "Rust", "C#", "Kotlin", "Swift"};

        // adapter kullanmadan string diziler list view, grid view veya spinner e bağlanamaz
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, diller);

        bnd7.listView.setAdapter(adapter);
        bnd7.gridView.setAdapter(adapter);
        bnd7.spinner.setAdapter(adapter);

        bnd7.listView.setOnItemClickListener(((parent, view, position, id) -> {
            Snackbar.make(bnd7.getRoot(), "List View: " + diller[position] + " (İndis: " + position + ")", Snackbar.LENGTH_LONG).show();
        }));

        bnd7.gridView.setOnItemClickListener(((parent, view, position, id) -> {
            Snackbar.make(bnd7.getRoot(), "Grid View: " + diller[position] + " (İndis: " + position + ")", Snackbar.LENGTH_LONG).show();
        }));

        bnd7.spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                Snackbar.make(bnd7.getRoot(), "Spinner"  + diller[position] + " (İndis: " + position + ")", Snackbar.LENGTH_LONG).show();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        Intent intent = new Intent(MainActivity7.this, MainActivity8.class);
        startActivity(intent);


    }
}