package com.example;
//interface Payment{
//    void pay(double amount);
//}
//class UPI implements Payment{
//@Override
//public void pay(double amount) {
//    System.out.print(amount + "done by UPI");
//}
//}
//class Card implements Payment{
//    @Override
//    public void pay(double amount) {
//        System.out.print(amount + "done by card");
//    }
//}
interface Printable {
    void print();
}

interface Scannable {
    void scan();
}

class AllInOnePrinter  implements Printable, Scannable {
@Override
    public void print() {
        System.out.println("printing...");
    }

    public void scan() {
        System.out.println("Scanning...");
    }
}
public class oops10 {
    public static void main(String[] args){
//        Payment p1 = new UPI();
//        Payment p2 = new Card();
//
//        p1.pay(500);
//        p2.pay(500);
        AllInOnePrinter p = new AllInOnePrinter();

        p.print();
        p.scan();
    }
}
