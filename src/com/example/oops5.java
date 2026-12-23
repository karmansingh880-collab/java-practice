package com.example;
//class Emp{
//    private String name;
//    private int salary;
//    private static int employeecount;
//
//    Emp(String name, int salary){
//        this.name=name;
//        this.salary=salary;
//        employeecount++;
//    }
//    String getName(){
//        return name;
//    }
//    int getSalary(){
//        return salary;
//    }
//    void increaseSalry(int value){
//        if(value>0){
//            salary+=value;
//        }
//    }
//    static int getEmployeecount(){
//        return employeecount;
//    }
//    void display(){
//        System.out.print(name+" "+salary+" ");
//    }
//}

class counter{
    int value=0;
    static int total=0;
    counter(){
        total++;
    }
    void increase(){
        value+=5;
        total++;
    }
}
public class oops5 {
    public static void main(String[] args){


//        Emp e1 = new Emp("Tom", 50000);
//        Emp e2 = new Emp("Pika", 60000);
//
//        e1.increaseSalry(5000);
//
//        e1.display();
//        e2.display();
//
//        System.out.println(Emp.getEmployeecount());




    }
}
