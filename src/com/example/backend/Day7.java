package com.example.backend;
//
//class Account{
//    private String owner;
//    private double balance;
//    private static int AccoutCounter=0;
//
//    Account(String owner, double balance){
//        this.owner=owner;
//        if (balance>=0) {
//            this.balance = balance;
//        }else{
//            this.balance=0;
//        }
//        AccoutCounter++;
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
//    public double getBalance(){
//        return  balance;
//    }
//
//    public static int getTotalAccounts(){
//        return  AccoutCounter;
//    }
//     boolean transfer(Account other, double amount){
//        if(this.withdraw(amount)){
//            other.deposit(amount);
//            return true;
//        }
//        return false;
//    }
//}
//class Wallet {
//    private String owner;
//    private double balance;
//
//    Wallet(String owner, double balance) {
//        this.owner = owner;
//        this.balance = balance;
//    }
//    String getOwner() { return owner; }
//    double getBalance() { return balance; }
//
//    boolean pay(double amount) {
//        if (amount > 0 && amount <= balance) {
//            balance -= amount;
//            return true;
//        }
//        return false;
//    }
//    boolean transfer(Wallet other, double amount) {
//        if(this.pay(amount)){
//            other.balance += amount;
//            return true;
//        }
//        return false;
//    }
//
//}
class Vehicle{
    String brand;
    Double speed;

    Vehicle(String brand, double speed){
        this.brand=brand;
        this.speed=speed;

    }

    void start(){
        System.out.print(brand+" starts ");
    }
    void describe(){
        System.out.println("vehicle is "+brand +" and speed is "+speed);
    }
    void describe(String prefix){
        System.out.print(prefix);
        describe();
    }


}
class Car extends Vehicle{
    int door;
    Car(String brand,double speed, int door){

        super(brand,speed);
        this.door=door;
    }
    @Override
    void start(){
        super.start();
        System.out.println("car engine on");
    }

    @Override
    void describe() {
        super.describe();
        System.out.print("Doors "+door);
    }

}
class Bike extends Vehicle{
    boolean hasCarrier;
    Bike(String brand,double speed,boolean hasCarrier){
        super(brand,speed);
        this.hasCarrier=hasCarrier;
    }
    @Override
    void start(){
        super.start();
        System.out.println("bike raise on");
    }

    @Override
    void describe() {
        super.describe();
        System.out.print("hasCarried "+hasCarrier);
    }
}
class Truck extends Vehicle{
    double loadCapacity;
    Truck(String brand,double speed, double loadCapacity){
        super(brand,speed);
        this.loadCapacity=loadCapacity;
    }
    @Override
    void start(){
        super.start();
        System.out.println("truck engine on");
    }

    @Override
    void describe() {
        super.describe();
        System.out.print("loadCapacity "+loadCapacity);

    }
}


public class Day7 {
    public static void main(String [] method){
//        Account a = new Account("Ravi", 500);
//        Account b = new Account("Asha", 100);
//
//        System.out.println(a.transfer(b, 200));                      // true
//        System.out.println(a.getBalance() + " " + b.getBalance());   // 300.0 300.0
//
//        System.out.println(a.transfer(b, 1000));                     // false
//        System.out.println(a.getBalance() + " " + b.getBalance());   // 300.0 300.0
//        Wallet a = new Wallet("Ravi", 500);
//        Wallet b = new Wallet("Asha", 100);
//        System.out.println(a.getOwner());          // expected Ravi
//        System.out.println(a.pay(500));            // expected true
//        try {
//            a.transfer(null, 100);
//        } catch (NullPointerException e) {
//            System.out.println("Crashed: " + e.getMessage());
//        }
//        System.out.println(a.getBalance());    // 200.0, the 100 is gone        System.out.println(b.getBalance());        // expected 100.0


        Vehicle[] Transport=new Vehicle[3];
        Transport[0]=new Car("Honda",120,4);
        Transport[1]=new Bike("Splendor",60,false);
        Transport[2]=new Truck("tata",50,4);
    for(Vehicle i:Transport){
        i.start();
        i.describe();
    }
    Transport[0].describe("Info: ");


    }

}