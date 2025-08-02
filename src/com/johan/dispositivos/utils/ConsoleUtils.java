package com.johan.dispositivos.utils;

public class ConsoleUtils {
    public static void lineBreak() {
        System.out.println();
    }

    public static void lineBreak(int n) {
        for (int i = 0; i < n; i++) {
            System.out.println();
        }
    }
    
    public static void printDivider(String title) {
        for(int i = 0; i <= title.length(); i++){
            System.out.print("=");
        }
        System.out.println();
    }

    public static void printTitle(String title) {
        lineBreak();
        printDivider(title);
        System.out.println(title);
        printDivider(title);
        lineBreak();
    }


    public static void printSubTitle(String subtitle){
        System.out.println(subtitle);
        lineBreak();
    }

    public static void messageDeviceOff(String message, String message1){
        System.out.println(message);
        System.out.println(message1);
        lineBreak();
    }
}