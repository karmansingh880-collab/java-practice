package com.example.backend;
import java.util.*;


//class Vehicle{
//    String brand;
//    Double speed;
//
//    Vehicle(String brand, double speed){
//        this.brand=brand;
//        this.speed=speed;
//
//    }
//
//    void start(){
//        System.out.print("start ");
//    }
//    void describe(){
//        System.out.println("vehicle is "+brand +" and speed is "+speed);
//    }
//
//
//}
//class Car extends Vehicle{
//    Car(String brand,double speed){
//        super(brand,speed);
//    }
//    @Override
//    void start(){
//        super.start();
//        System.out.println("car engine on");
//    }
//
//    @Override
//    void describe() {
//        super.describe();
//    }
//    void OpenDoors(){
//        System.out.println("car door open");
//    }
//}
//class Bike extends Vehicle{
//    Bike(String brand,double speed){
//        super(brand,speed);
//    }
//    @Override
//    void start(){
//        super.start();
//        System.out.println("bike raise on");
//    }
//
//    @Override
//    void describe() {
//        super.describe();
//    }
//}
//class Truck extends Vehicle{
//    Truck(String brand,double speed){
//        super(brand,speed);
//    }
//    @Override
//    void start(){
//        super.start();
//        System.out.println("truck engine on");
//    }
//
//    @Override
//    void describe() {
//        super.describe();
//    }
//}

//abstract class Shape{
//    abstract double area();
//    void print(){
//        System.out.println("Area is "+area());
//    }
//    class Circle extends Shape{
//        double r;
//        Circle(double r){
//            this.r=r;
//        }
//        @Override
//        double area(){
//            return Math.PI*r*r;
//        }
//    }
//interface Payment {
//    boolean pay(double amount);
//    default void receipt(double amount) {
//        System.out.println("Paid " + amount);
//    }
//}
//class UpiPayment implements Payment {
//    @Override
//    public boolean pay(double amount) {        // must be public
//        return amount <= 100000;
//    }
//}
//enum PaymentStatus {
//            SUCCESS("Payment done"), FAILED("Payment failed");
//            private final String message;
//            PaymentStatus(String message) { this.message = message; }
//            String getMessage() { return message; }
//        }
//        PaymentStatus s = PaymentStatus.SUCCESS;
//switch (s) {
//        case SUCCESS -> System.out.println("ok");
//    case FAILED -> System.out.println("no");
//}

//}

//class BankAccount{
//    private String owner;
//    private double balance;
//    private static int totalAccounts=0;
//
//    BankAccount(String owner, double balance){
//        this.owner=owner;
//        this.balance=balance;
//        totalAccounts++;
//    }
//    boolean deposit(double amount){
//        if (amount>0){
//            balance+=amount;
//            return true;
//        }
//        else{
//            return  false;
//        }
//    }
//    boolean withdraw(double amount){
//        if(amount>0 && amount<=balance) {
//            balance -= amount;
//            return true;
//        }
//        else{
//            return false;
//        }
//    }
//    public double getbalance(){
//        return  balance;
//    }
//
//    public static int getTotalAccounts(){
//        return  totalAccounts;
//    }
//}

//interface Payment{
//    void pay(int amount);
//}
//class UPIPayment implements Payment{
//    public void pay(int amount){
//        System.out.println("Paid"+amount+" using UPI");
//    }
//}
//class CardPayment implements Payment{
//    public void pay(int amount){
//        System.out.println("Paid " + amount + " using Card");
//    }
//}
interface Printer{
    void  print(String text);
    default void printTwice(String text){
        print(text);
        print(text);
    }
    static boolean isvalid(String text){
        return text!=null && !text.isBlank();
    }
}
//interface Camera {
//    default void start() { System.out.println("Camera: click"); }
//}
//
//interface Phone {
//    default void start() { System.out.println("Phone: ring"); }
//}
//
//class SmartPhone implements Camera, Phone {
//    @Override
//    public void start() {
//        Camera.super.start();
//        Phone.super.start();
//    }
//}
interface Notifier {
    // TODO 1: abstract method send, takes a String, returns nothing
    void send(String text);
    void log(String text);

    // TODO 2: default method sendUrgent, calls send with "URGENT: " in front

    default void sendUrgent(String text){
        send("Urgent "+text);
    }
    // TODO 3: static method isValid, returns false if msg is null or blank
    static boolean isValid(String text) {
        return text != null && !text.isBlank();
    }
}

class EmailNotifier implements Notifier {
    // TODO 4: print "Email: " + msg
    @Override
    public void send(String msg) {
        System.out.println("Email: "+msg);
    }
    public void log(String text){
        System.out.println("server in");
    }
}

class SmsNotifier implements Notifier {
    // TODO 5: print "SMS: " + msg
    @Override
    public void send(String msg) {
        System.out.println("SMS: "+msg);
    }
    public void log(String text){
        System.out.println("server out");
    }
}



//enum PaymentStatus { SUCCESS, FAILED }


public class day2 {
    public static void main(String[] args){
//        BankAccount b1=new BankAccount("a",50000);
//        BankAccount b2=new BankAccount("b",60000);
//        System.out.println(b1.withdraw(-100));      // false
//        System.out.println(b1.withdraw(99999999));  // false
//        System.out.println(b1.withdraw(10000));     // true
//        System.out.println(b1.getbalance());
//        System.out.println(BankAccount.getTotalAccounts());  // 2

//        Vehicle v1 = new Car("Honda", 4);
//        Vehicle v2 = new Bike("Hero",55);
//        Vehicle v3 = new Truck("Tata",50);
//        for(Vehicle i: new Vehicle[]{v1, v2, v3}){
//            i.start();
//            i.describe();
//        }
//        System.out.println(v1 instanceof Car);
//        System.out.println(v1 instanceof Bike);
////        v1.openDoors();
//        ((Car) v1).OpenDoors();
//        try {
//            Bike b = (Bike) v1;
//        } catch (Exception e) {
//            System.out.println("this has "+e);
//        }
//        Payment p1 = new UPIPayment();
//        p1.pay(500);
//        Payment p2 = new CardPayment();
//        p2.pay(1000);
//        PaymentStatus s = PaymentStatus.SUCCESS;
//        System.out.print(s);

        Notifier[] list = {new EmailNotifier(), new SmsNotifier()};
        String msg = "Server down";
        // TODO 6: if msg is valid, loop over list and call send and sendUrgent
        if (Notifier.isValid(msg)) {
            for (Notifier i : list) {
                i.send(msg);
                i.sendUrgent(msg);
                i.log(msg);
            }
        }

    }
}
