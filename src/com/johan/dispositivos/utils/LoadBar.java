package com.johan.dispositivos.utils;

public class LoadBar {
    public static void loadBar(){
        int total = 50; // longitud de la barra

        for (int i = 0; i <= total; i++) {
            int porcentaje = (i * 100) / total;
            String barra = "=".repeat(i) + " ".repeat(total - i);
            System.out.print("\r[" + barra + "] " + porcentaje + "%");
            
            try {
                Thread.sleep(50); // manejar la excepción aquí
            } catch (InterruptedException e) {
                System.out.println("\nCarga interrumpida.");
                return; // salir del método si se interrumpe
            }
        }
        System.out.println("");
    }
}