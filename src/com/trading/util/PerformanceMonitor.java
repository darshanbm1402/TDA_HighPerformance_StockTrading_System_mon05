package com.trading.util;

public class PerformanceMonitor {

    public static void displayMetrics() {
        Runtime runtime = Runtime.getRuntime();
        long totalMemory = runtime.totalMemory() / (1024 * 1024);
        long freeMemory = runtime.freeMemory() / (1024 * 1024);
        long usedMemory = totalMemory - freeMemory;
        System.out.println( "\n====== PERFORMANCE METRICS ======" );
        System.out.println( "Available Processors : " + runtime.availableProcessors());
        System.out.println( "Total Memory : " + totalMemory + " MB" );
        System.out.println( "Used Memory : " + usedMemory + " MB" );
        System.out.println( "Free Memory : " + freeMemory + " MB" );
        System.out.println( "=================================" );
    }
}