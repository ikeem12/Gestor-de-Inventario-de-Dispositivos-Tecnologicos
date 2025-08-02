package com.johan.dispositivos.menu;

import java.util.ArrayList;
import java.util.Scanner;

import com.johan.dispositivos.model.Computer;
import com.johan.dispositivos.model.Devices;
import com.johan.dispositivos.model.Printer;
import com.johan.dispositivos.model.Tv;
import com.johan.dispositivos.utils.ConsoleUtils;
import com.johan.dispositivos.service.DeviceService;

public class ConsoleMenu {
    public static void showMenu(){
        Scanner scan = new Scanner(System.in);
        ArrayList<Devices> devices = new ArrayList<>();
        int optionSelect;

        ConsoleUtils.printTitle("Gestor de Inventario de Dispositivos Tecnológicos");

        System.out.println("¿Que accion quieres realizar?");
        ConsoleUtils.lineBreak();

        System.out.println("1. Registrar dispositivo");
        System.out.println("2. Encender dispositivo");
        System.out.println("3. Apagar dispositivo");
        System.out.println("4. Encender WiFi");
        System.out.println("5. Encender Bluetooth");
        System.out.println("6. Conectar dispositivo por bluetooth");
        System.out.println("7 Listar todos los dispositivos registrados");
        System.out.println("8. Salir");
        ConsoleUtils.lineBreak();


        do {
            optionSelect = scan.nextInt();
            int selectDevice = 0;
            ArrayList<Devices> devicesOn = new ArrayList<>();

            switch (optionSelect) {
                case 1:
                    ConsoleUtils.printTitle("¿Que tipo de dispositivo quieres registrar?");
                    System.out.println("1. Computadora");
                    System.out.println("2. Impresora");
                    System.out.println("3. Televisor");
                    ConsoleUtils.lineBreak();

                    selectDevice = scan.nextInt();

                    ConsoleUtils.lineBreak();
                    System.out.println("¿Ingresa la marca del Dispositivo?");
                    String brand = scan.next();

                    ConsoleUtils.lineBreak();
                    System.out.println("¿Ingresa el modelo del Dispositivo?");
                    String model = scan.next();

                    switch (selectDevice) {
                        case 1:
                            devices.add(new Computer(brand, model));
                            ConsoleUtils.lineBreak();
                            System.out.println("Computadora registrada");
                            ConsoleUtils.lineBreak();
                            break;
                        case 2:
                            devices.add(new Printer(brand, model));
                            ConsoleUtils.lineBreak();
                            System.out.println("Impresora registrada");
                            ConsoleUtils.lineBreak();
                            break;
                        case 3:
                            devices.add(new Tv(brand, model));
                            ConsoleUtils.lineBreak();
                            System.out.println("Televisor registrado");
                            ConsoleUtils.lineBreak();
                            break;
                        default:
                            ConsoleUtils.lineBreak();
                            System.out.println("Por favor, escoge una opcion correcta");
                            ConsoleUtils.lineBreak();
                    }
                    break;

                case 2:
                    ConsoleUtils.printTitle("¿Que dispositivo quieres encender?");

                    DeviceService.showRegisteredDevices(devices, true);

                    if (devices.isEmpty()) {
                        ConsoleUtils.messageDeviceOff("no hay dispositivos registrados", "por favor, registra un dispositivo para encender");
                        break;
                    }

                    ConsoleUtils.lineBreak();

                    selectDevice = scan.nextInt() - 1;

                    DeviceService.onOffConectDevice(devices, selectDevice, "on");
                    break;
                    
                case 3:
                    ConsoleUtils.printTitle("¿Que dispositivo quieres apagar?");

                    ConsoleUtils.printSubTitle("Dispositivos encendidos:");

                    devicesOn = DeviceService.showDevicesOn(devices);

                    if (devicesOn.isEmpty()) {
                        ConsoleUtils.messageDeviceOff("no hay dispositivos encendidos", "por favor, enciende un dispositivo");
                        break;
                    }

                    ConsoleUtils.lineBreak();

                    selectDevice = scan.nextInt() - 1;

                    DeviceService.onOffConectDevice(devicesOn, selectDevice, "off");
                    break;
                
                case 4:
                    ConsoleUtils.printTitle("¿Que dispositivo quieres enceder el wifi?");

                    ConsoleUtils.printSubTitle("Dispositivos encendidos:");

                    devicesOn = DeviceService.showDevicesOn(devices);

                    if (devicesOn.isEmpty()) {
                        ConsoleUtils.messageDeviceOff("no hay dispositivos encendidos", "por favor, enciende un dispositivo");
                        break;
                    }

                    ConsoleUtils.lineBreak();

                    selectDevice = scan.nextInt() - 1;

                    DeviceService.onOffConectDevice(devicesOn, selectDevice, "wifi");
                    break;

                case 5:
                    ConsoleUtils.printTitle("¿A que dispositivo le quieres encender el bluetooth?");

                    ConsoleUtils.printSubTitle("Dispositivos encendidos:");

                    devicesOn = DeviceService.showDevicesOn(devices);

                    if (devicesOn.isEmpty()) {
                        ConsoleUtils.messageDeviceOff("no hay dispositivos encendidos", "por favor, enciende un dispositivo");
                        break;
                    }

                    ConsoleUtils.lineBreak();
                    
                    selectDevice = scan.nextInt() - 1;

                    DeviceService.onOffConectDevice(devicesOn, selectDevice, "bluetooth");
                    break;
                
                case 6:
                    ArrayList<Devices> devicesBluetooth = new ArrayList<>();

                    ConsoleUtils.printTitle("Que dispositivos quiere conectar por bluetooth");
                    ConsoleUtils.printSubTitle("Dispositivos encendidos:");

                    devicesOn = DeviceService.showDevicesOn(devices);

                    if (devicesOn.isEmpty()) {
                        ConsoleUtils.messageDeviceOff("no hay dispositivos encendidos", "por favor, enciende un dispositivo");
                        break;
                    }

                    ConsoleUtils.lineBreak();

                    System.out.println("Seleccione el primer dispositivo a conectar");
                    ConsoleUtils.lineBreak();

                    selectDevice = scan.nextInt() - 1;

                    devicesBluetooth.add(devicesOn.get(selectDevice));

                    ConsoleUtils.lineBreak();

                    System.out.println("Seleccione el segundo dispositivo a conectar");

                    ConsoleUtils.lineBreak();
                    
                    selectDevice = scan.nextInt() - 1;

                    devicesBluetooth.add(devicesOn.get(selectDevice));

                    DeviceService.conectDevicesBluetooth(devicesBluetooth);

                    break;

                case 7:
                    ConsoleUtils.printTitle("Dispositivos registrados");
                    DeviceService.showRegisteredDevices(devices);
                    break;

                case 8:
                    ConsoleUtils.lineBreak();
                    System.out.println("Hasta la proxima");
                    break;

                default:
                    ConsoleUtils.lineBreak();
                    System.out.println("Por favor, escoge una opcion correcta");
                    break;
            }
        } while (optionSelect != 7);

        scan.close();
    }
}