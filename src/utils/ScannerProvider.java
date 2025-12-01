package utils;

import java.util.Scanner;

public class ScannerProvider {
    private static final Scanner instance = new Scanner(System.in);
    public static final Object SCANNER_LOCK = new Object();

    private ScannerProvider() {
    }



    public static Scanner getScanner() {
        return instance;
    }
}
