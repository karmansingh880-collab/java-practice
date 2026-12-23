package com.example;
//class BankAccount{
//    private String owner;
//    private int balance;
//    BankAccount(String owner,int balance){
//        this.owner=owner;
//        this.balance=balance;
//    }
//    public String getOwner(){
//        return owner;
//    }
//    public int getBalance(){
//        return  balance;
//    }
//    public void withdraw(int amount){
//        if(amount>0 && amount<=balance){
//            balance-=amount;
//        }
//    }
//    public void deposit(int amount){
//        if(amount>0){
//            balance+=amount;
//        }
//    }
//}

class Employee{
    private String name;
    private int salary;
    Employee(String name, int salary){
        this.name=name;
        this.salary=salary;
    }

    public int getSalary(){
        return  salary;
    }
    public String getName(){
        return name;
    }
    public void increaseSalary(int amount){
        if(amount>0){
            salary+=amount;
        }
    }

    public void display(){
        System.out.print(name+ " "+salary);
    }
}

public class oops3 {
    public static void main(String[] args){
//        BankAccount a1 = new BankAccount("Karman", 1000);
//
//        a1.deposit(500);
//        a1.withdraw(300);
//
//        System.out.println(a1.getOwner());
//        System.out.println(a1.getBalance());
        Employee e1 = new Employee("Karman", 50000);

        e1.increaseSalary(5000);

        e1.display();
    }
}
