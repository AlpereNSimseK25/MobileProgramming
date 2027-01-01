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

        bnd.toolbar.setTitle("Ana Sayfa");
        setSupportActionBar(bnd.toolbar);

    }
    public boolean onCreateOptionsMenu(android.view.Menu menu) {
        getMenuInflater().inflate(R.menu.toolbar_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@androidx.annotation.NonNull android.view.MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.i1) {
            startActivity(new android.content.Intent(this, MainActivity.class));
            return true;
        }
        else if (id == R.id.i2) {
            startActivity(new android.content.Intent(this, MainActivity2.class));
            return true;
        }
        else if (id == R.id.i3) {
            startActivity(new android.content.Intent(this, MainActivity3.class));
            return true;
        }
        else if (id == R.id.i4) {
            startActivity(new android.content.Intent(this, MainActivity4.class));
            return true;
        }
        else if (id == R.id.i5) {
            startActivity(new android.content.Intent(this, MainActivity5.class));
            return true;
        }
        else if (id == R.id.i6) {
            startActivity(new android.content.Intent(this, MainActivity6.class));
            return true;
        }
        else if (id == R.id.i7) {
            startActivity(new android.content.Intent(this, MainActivity7.class));
            return true;
        }
        else if (id == R.id.i8) {
            startActivity(new android.content.Intent(this, MainActivity8.class));
            return true;
        }
        else if (id == R.id.i9) {
            startActivity(new android.content.Intent(this, MainActivity9.class));
            return true;
        }
        else if (id == R.id.i10) {
            startActivity(new android.content.Intent(this, MainActivity10.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}