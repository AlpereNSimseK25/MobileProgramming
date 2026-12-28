package com.example.hafta_1_final;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.hafta_1_final.databinding.FragmentSecondBinding;

public class SecondFragment extends Fragment {

    private FragmentSecondBinding bnd2;

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        bnd2 = FragmentSecondBinding.inflate(inflater, container, false);
        bnd2.button22.setOnClickListener(view ->{
            Navigation.findNavController(view).navigate(R.id.action_secondFragment_to_thirdFragment);
        });
        // gelen argümanları safe args ile al
        if(getArguments() != null){
            SecondFragmentArgs bundle = SecondFragmentArgs.fromBundle(getArguments());

            String gelenIsim = bundle.getIsim();
            int gelenYas = bundle.getYas();

            bnd2.textView222.setText("İsim: " + gelenIsim + "\nYaş: " + gelenYas);
        }
        else{
            bnd2.textView222.setText("veri gelmedi");
        }

        bnd2.button221.setOnClickListener(view ->{

            // müsteriler sınıfından nesne türetme
            Müsteriler yeniMüsteri = new Müsteriler("Alp",25);

            // safe args ile nesneyi aksiyona ekle ve gönder
            com.example.hafta_1_final.SecondFragmentDirections.ActionSecondFragmentToThirdFragment action =
                    SecondFragmentDirections.actionSecondFragmentToThirdFragment(yeniMüsteri);

            Navigation.findNavController(view).navigate(action);
        });

        return bnd2.getRoot();
    }
}