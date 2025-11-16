package com.example.task04;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class Task04Main {

    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));

        System.out.println(getSeason(-5));
    }

    static String getSeason(int monthNumber) {
        if (monthNumber < 1 || monthNumber > 12)
            throw new MyException("monthNumber "+monthNumber+" is invalid, month number should be between 1..12");

        return switch (monthNumber) {
            case 12, 1, 2 -> "зима";
            case 3, 4, 5 -> "весна";
            case 6, 7, 8 -> "лето";
            default -> "осень";
        };
    }

    public static class MyException extends IllegalArgumentException {
        public MyException(String message){
            super(message);
        }
        public MyException(String message, Throwable cause){
            super(message,cause);
        }
    }
}