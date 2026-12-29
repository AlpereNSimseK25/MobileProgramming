package com.example.hafta2_2final;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.NavigationUI;

import com.example.hafta2_2final.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding bnd;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        bnd = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(bnd.getRoot());

        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.fragmentContainerView);

        if(navHostFragment != null){
            NavigationUI.setupWithNavController(bnd.navigationView, navHostFragment.getNavController());

            ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                    this,
                    bnd.main, // DrawerLayout un id si
                    bnd.toolbar2, // toolbar ın id si
                    R.string.open_drawer,
                    R.string.close_drawer);
            bnd.main.addDrawerListener(toggle);
            toggle.syncState();
        }


    }
}