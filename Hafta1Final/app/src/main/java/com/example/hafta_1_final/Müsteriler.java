package com.example.hafta_1_final;

import java.io.Serializable;

public class Müsteriler implements Serializable {
    private String isim;
    private int yas;

    public Müsteriler(){

    }
    public Müsteriler(String isim, int yas){
        this.isim=isim;
        this.yas=yas;
    }

    public String getIsim(){
        return isim;
    }

    public int getYas(){
        return yas;
    }
}
