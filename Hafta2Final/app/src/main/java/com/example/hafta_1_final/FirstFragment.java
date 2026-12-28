package com.example.hafta_1_final;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.hafta_1_final.databinding.FragmentFirstBinding;

public class FirstFragment extends Fragment {

    private FragmentFirstBinding bnd;

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        bnd = FragmentFirstBinding.inflate(inflater, container, false);
        bnd.button11.setOnClickListener(view ->{
            Navigation.findNavController(view).navigate(R.id.action_firstFragment_to_secondFragment);
        });

        bnd.button111.setOnClickListener(view -> {
            // gönderilecek veriler girilir
            String Isim = "Alperen";
            int yas = 20;

            // first fragmentten second fragment e göndereceğmiz veriler
            com.example.hafta_1_final.FirstFragmentDirections.ActionFirstFragmentToSecondFragment action =
                    FirstFragmentDirections.actionFirstFragmentToSecondFragment(Isim, yas);

            // second fragment e geçiş yapar
            Navigation.findNavController(view).navigate(action);
    });
        return bnd.getRoot();
    }
}