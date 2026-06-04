package com.trading.util;

import java.io.FileWriter;
import java.io.IOException;

public class FileManager {
    private static final String FILE_NAME = "trading_log.txt";

    public static void writeToFile( String data ) {
        try(FileWriter writer = new FileWriter( FILE_NAME, true)) {
            writer.write(data);
            writer.write("\n");
        } 
        catch(IOException e) {
            System.out.println( "File Write Error" );
        }
    }
}