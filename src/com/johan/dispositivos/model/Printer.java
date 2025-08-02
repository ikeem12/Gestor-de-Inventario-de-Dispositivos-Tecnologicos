package com.johan.dispositivos.model;

public class Printer extends Devices {
    public Printer(String brand , String model){
        super(brand, model);
    }

    public String getTipo(){
        return "Impresora: ";
    }
}
