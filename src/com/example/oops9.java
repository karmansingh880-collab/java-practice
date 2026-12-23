//package com.example;
//abstract class Vehicle{
//    String brand;
//    Vehicle(String brand){
//        this.brand=brand;
//    }
//    void displaybrand(){
//        System.out.println(brand);
//    }
//
//    abstract void start();
//}
//class Car extends Vehicle{
//    Car(String brand){
//        super(brand);
//    }
//    @Override
//    void start(){
//        System.out.println("Car starts with key");
//    }
//}
//class Bike extends Vehicle{
//    Bike(String brand){
//        super(brand);
//    }
//    @Override
//    void start(){
//        System.out.println("Bike starts with button");
//    }
//}
//
//
//public class oops9 {
//    public static void main(String[] args){
//        Vehicle v1 = new Car("Toyota");
//        Vehicle v2 = new Bike("Honda");
//
//        v1.displaybrand();
//        v1.start();
//
//        v2.displaybrand();
//        v2.start();
//    }
//}
