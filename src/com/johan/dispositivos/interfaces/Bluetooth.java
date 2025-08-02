package com.johan.dispositivos.interfaces;

import com.johan.dispositivos.model.Devices;
import com.johan.dispositivos.utils.LoadBar;

public interface Bluetooth {
    default void turnOnBluetooth(){
        if (this instanceof Devices d) {
            if (d.on) {
                if (!d.onBluetooth) {
                    System.out.println("Encendiendo el bluetooth de " + d.brand + " " + d.model);
                    LoadBar.loadBar();
                    System.out.println("bluetooth encendido.");
                    d.onBluetooth = true;
                }else{
                    System.out.println("El dispositivo ya tiene encendido el bluetooth.");
                }
            } else {
                System.out.println("El dispositivo está apagado. No se puede encender el bluetooth.");
            }
        }
    }
}
