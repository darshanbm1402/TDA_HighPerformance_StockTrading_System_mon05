package com.trading.util;

import java.util.Scanner;

public class InputUtil {

    private static Scanner scanner = new Scanner(System.in);

    public static int getInt() {
        while(!scanner.hasNextInt()) {
            System.out.println( "Enter Valid Number" );
            scanner.next();
        }
        return scanner.nextInt();
    }

    public static double getDouble() {
        while(!scanner.hasNextDouble()) {
            System.out.println( "Enter Valid Number" );
            scanner.next();
        }
        return scanner.nextDouble();
    }

    public static String getString() {
        return scanner.next();
    }
}