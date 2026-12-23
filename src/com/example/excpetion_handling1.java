package com.example;

public class excpetion_handling1 {
    public static void main(String[] args) {
//        System.out.println("START");
//        try{
//            int result=10/0;
//            System.out.println("calculation completed");
//        }catch(ArithmeticException e){
//            System.out.println("cannot divide by zero");
//        }
//        System.out.println("END");


        try {
            int n = Integer.parseInt("abc");
            System.out.println("A");
        } catch (ArithmeticException e) {
            System.out.println("B");
        } catch (NumberFormatException e) {
            System.out.println("C");
        } catch (Exception e) {
            System.out.println("D");
        }

        System.out.println("End");
    }



}
