package com.example.hafta_1_final;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.hafta_1_final.databinding.FragmentSecondBinding;

public class SecondFragment extends Fragment {

    private FragmentSecondBinding bnd;

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        bnd = FragmentSecondBinding.inflate(inflater, container, false);
        bnd.button22.setOnClickListener(view ->{
            Navigation.findNavController(view).navigate(R.id.action_secondFragment_to_thirdFragment);
        });
        return bnd.getRoot();
    }
}