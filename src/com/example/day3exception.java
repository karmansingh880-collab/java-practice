package com.example;

public class day3exception {
    public static void main(String[] args) {

        try {
            System.out.println("Opening file");

            int result = 10 / 0;

            System.out.println("Reading file");

        } catch (ArithmeticException e) {
            System.out.println("Something went wrong");

        } finally {
            System.out.println("Closing resource");
        }

        System.out.println("Application continues");
    }
}
