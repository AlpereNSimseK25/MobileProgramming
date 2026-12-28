package com.example.hafta_1_final;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.hafta_1_final.databinding.FragmentThirdBinding;

public class ThirdFragment extends Fragment {

    private FragmentThirdBinding bnd3;

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        bnd3 = FragmentThirdBinding.inflate(inflater, container, false);
        bnd3.button33.setOnClickListener(view ->{
            Navigation.findNavController(view).navigate(R.id.action_thirdFragment_to_firstFragment);
        });

        if (getArguments() != null){

            // safe args ile gelen nesneyi al
            ThirdFragmentArgs bundle = com.example.hafta_1_final.ThirdFragmentArgs.fromBundle(getArguments());
            Müsteriler gelenMüsteri = bundle.getMusteriler();

            // 2.getter metotlarıyla textview 331 içine yazılır
            bnd3.textView331.setText("İsim: " + gelenMüsteri.getIsim() + "\nYaş: " + gelenMüsteri.getYas());

        }

        return bnd3.getRoot();
    }
}