package com.example;
//class calculator {
//    int area(int size) {
//        return size * size;
//    }
//    int area(int length,int width){
//        return length*width;
//    }
//    double area(double radius){
//        return 3.14*radius*radius;
//    }
//}
class Payment {
    void pay(int amount) {
        System.out.print("payment " + amount);
    }
}

    class UPI extends Payment {
        @Override
        void pay(int amount) {
            System.out.print("payment " + amount);
        }
        void pay(int amount, String phone){
            System.out.print("upi payment: "+amount +" from "+phone);
        }
    }

public class oops11 {
    public static void main(String[] args){
        Payment p = new UPI();
        p.pay(500);
    }
}
