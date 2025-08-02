package com.johan.dispositivos.model;

import com.johan.dispositivos.interfaces.Bluetooth;

public class Computer extends Devices implements Bluetooth {
    public Computer(String brand , String model){
        super(brand, model);
    }

    public String getTipo(){
        return "Computadora: ";
    }
}