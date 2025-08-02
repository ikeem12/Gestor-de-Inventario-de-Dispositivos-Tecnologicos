package com.johan.dispositivos.model;

import com.johan.dispositivos.interfaces.Bluetooth;

public class Tv extends Devices implements Bluetooth{
    public Tv(String brand , String model){
        super(brand, model);
    }

    public String getTipo(){
        return "Televisor: ";
    }
}
