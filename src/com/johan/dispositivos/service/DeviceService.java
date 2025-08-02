package com.johan.dispositivos.service;

import java.util.ArrayList;

import com.johan.dispositivos.interfaces.Bluetooth;
import com.johan.dispositivos.model.Devices;
import com.johan.dispositivos.utils.ConsoleUtils;
import com.johan.dispositivos.utils.LoadBar;

public class DeviceService extends LoadBar {
    public static void showRegisteredDevices(ArrayList<Devices> devices, boolean index) {
        if (index && !devices.isEmpty()) {
            for (int i = 0; i < devices.size(); i++) {
                Devices d = devices.get(i);
                System.out.println((i + 1) + ". " + d.getTipo() + d.getSimpleName());
            }
        }
    }

    public static void showRegisteredDevices(ArrayList<Devices> devices) {
        if (devices.isEmpty()) {
            System.out.println("No hay dispositivos Registrados.");
            return;
        }

        for (Devices d : devices) {
            System.out.println(d.getTipo() + d.getSimpleName());
        }
    }

    public static ArrayList<Devices> showDevicesOn(ArrayList<Devices> devices) {
        ArrayList<Devices> devicesOn = new ArrayList<>();
        int index = 1;
        for (Devices d : devices) {
            if (d.devicesOn()) {
                System.out.println(index + ". " + d.getTipo() + " " + d.getSimpleName());
                devicesOn.add(d);
                index++;
            }
        }

        return devicesOn;
    }

    public static void onOffConectDevice(ArrayList<Devices> devices, int selectDevice, String option){
        if (selectDevice >= 0 && selectDevice < devices.size()) {
            switch (option) {
                case "on":
                    ConsoleUtils.lineBreak();
                    devices.get(selectDevice).encender();
                    ConsoleUtils.lineBreak();
                    break;

                case "off":
                    ConsoleUtils.lineBreak();
                    devices.get(selectDevice).apagar();
                    ConsoleUtils.lineBreak();
                    break;

                case "wifi":
                    ConsoleUtils.lineBreak();
                    devices.get(selectDevice).conectarWifi();
                    ConsoleUtils.lineBreak();
                    break;
                
                case "bluetooth":
                    Devices selectDeviceOn = devices.get(selectDevice);
                    if (selectDeviceOn instanceof Bluetooth b) {
                        ConsoleUtils.lineBreak();
                        b.turnOnBluetooth();
                        ConsoleUtils.lineBreak();
                    }
                    else{
                        ConsoleUtils.lineBreak();
                        System.out.println("El disposito seleccionado no soporta bluetooth");
                        ConsoleUtils.lineBreak();
                    }
                    break;
            }
        }else {
            ConsoleUtils.lineBreak();
            System.out.println("Por favor, escoge una opcion correcta");
        }
    }

    public static void conectDevicesBluetooth(ArrayList<Devices> devicesBluetooth){
        Devices device1 = devicesBluetooth.get(0);
        Devices device2 = devicesBluetooth.get(1);

        if (device1 == device2) {
            ConsoleUtils.lineBreak();
            System.out.println("Por favor, escoge dos dispositivos diferentes para la conexión Bluetooth ");
            ConsoleUtils.lineBreak();
            return;
        }

        if (!(device1 instanceof Bluetooth) && !(device2 instanceof Bluetooth)) {
            ConsoleUtils.lineBreak();
            System.out.println("Ninguno de los dos dispositivos soporta Bluetooth.");
            return;

        }else if (!(device1 instanceof Bluetooth)) {
            ConsoleUtils.lineBreak();
            System.out.println("El dispositivo " + device1.getSimpleName() + " no soporta Bluetooth.");
            ConsoleUtils.lineBreak();
            return;

        }else if (!(device2 instanceof Bluetooth)) {
            ConsoleUtils.lineBreak();
            System.out.println("El dispositivo " + device2.getSimpleName() + " no soporta Bluetooth.");
            ConsoleUtils.lineBreak();
            return;

        }

        for (Devices device: devicesBluetooth) {
            if (!device.onBluetooth) {
                ConsoleUtils.lineBreak();
                System.out.println("El dispositivo " + device.getSimpleName() + " no tiene el Bluetooth encendido.");
                ConsoleUtils.lineBreak();
                return;
            }
        }

        ConsoleUtils.lineBreak();
        System.out.println(device1.getSimpleName() + " se está conectando con " + device2.getSimpleName());
        loadBar();
        System.out.println("Conexión Bluetooth completada entre " + device1.getSimpleName() + " y " + device2.getSimpleName());
        ConsoleUtils.lineBreak();
    }
}