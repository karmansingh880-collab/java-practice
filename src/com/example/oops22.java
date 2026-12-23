package com.example;


interface paymentService{
    void pay(double amount);
}
class UpiPayment implements paymentService{

    public void pay(double amount) {
        System.out.print("paid using Upi");
    }
}
class OrderService{
    private paymentService paymentService;
    OrderService(paymentService paymentService){
        this.paymentService=paymentService;
    }
    void checkout(){
        paymentService.pay(500);
    }
}


public class oops22 {
}
