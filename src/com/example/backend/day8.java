package com.example.backend;

import java.util.*;

class SafeAccount{
    private String owner;
    private double balance;
    private final EnumMap<TransactionType, Integer> counts = new EnumMap<>(TransactionType.class);

    private void record(TransactionType type) {
        counts.put(type,counts.getOrDefault(type,0)+1);
    }



    SafeAccount(String owner,double balance){
        this.owner=owner;
        if (balance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative: " + balance);
        }
        this.balance=balance;
    }
    double getBalance() { return balance; }
    void withdraw(double amount) throws InsufficientBalanceException {       // changed
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid amount: " + amount);
        }
        if (amount > balance) {
            throw new InsufficientBalanceException(                          // changed
                    "Balance " + balance + " is less than " + amount);
        }
        balance -= amount;
        record(TransactionType.WITHDRAW);
    }
    void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Invalid amount: " + amount);
        balance += amount;
        record(TransactionType.DEPOSIT);
    }

    void transfer(SafeAccount other, double amount)throws InsufficientBalanceException{
        if(other==null){
            throw new IllegalArgumentException("");
        }
        this.withdraw(amount);
        other.deposit(amount);
        record(TransactionType.TRANSFER);

    }

    EnumMap<TransactionType, Integer> getCounts() { return counts; }

}
class InsufficientBalanceException extends Exception {
    InsufficientBalanceException(String message) {
        super(message);      // stores the message for getMessage()
    }
}
enum TransactionType{DEPOSIT, WITHDRAW, TRANSFER
}



public class day8 {
    public static void main(String[] args){
        SafeAccount a = new SafeAccount("Ravi", 500);
        SafeAccount b = new SafeAccount("Asha", 100);

        try {
            a.transfer(b, 9999);
            System.out.println("OK");
        } catch (InsufficientBalanceException e) {
            System.out.println("Low balance: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Wrong input: " + e.getMessage());
        }
        System.out.println(a.getBalance() + " " + b.getBalance());   // 300.0 300.0
    }
}