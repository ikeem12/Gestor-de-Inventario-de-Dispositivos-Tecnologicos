package com.johan.dispositivos.model;

import com.johan.dispositivos.utils.LoadBar;

public abstract class Devices extends LoadBar{
    public String brand;
    public String model;
    public boolean on;
    public boolean onWifi;
    public boolean onBluetooth;

    public Devices(String brand , String model) {
        this.brand  = brand;
        this.model  = model ;
        this.on = false;
        this.onWifi = false;
        this.onBluetooth = false;
    }

    public void encender() { 
        if (!on) {
            System.out.println("Encendiendo dipositivo " + brand + " " + model);
            loadBar();
            System.out.println("Dipositivo encendido.");
            on = true;
        }else{
            System.out.println("El dispositivo ya esta encendido");
        }
    }

    public void apagar() { 
        if (on) {
            System.out.println("Apagando dipositivo " + brand + " " + model);
            loadBar();
            System.out.println("Dipositivo apagado");
        }else{
            System.out.println("El dispositivo no esta encendido por lo cual no se puede apagar");
        }
    }

    public void conectarWifi(){
        if (on) {
            if (!onWifi) {
                System.out.println("Encendiendo el WiFi de " + brand + " " + model);
                loadBar();
                System.out.println("WiFi encendido.");
                onWifi = true;
            }else{
                System.out.println("El dispositivo ya tiene encendido el wifi.");
            }
        }else{
            System.out.println("El dispositivo está apagado. No se puede conectar al WiFi.");
        }
    }

    public String getSimpleName(){
        return brand + " " + model;
    }

    public boolean devicesOn(){
        return on;
    }

    public abstract String getTipo();
}