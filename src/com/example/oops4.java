package com.example;
class Employee1{
    private String name;
    private int salary;
    private static int employeecount;
    public static final String COMPANY="ABC";

    Employee1(String name, int salary){
        this.name=name;
        this.salary=salary;
        employeecount++;

    }
    String getName(){
        return name;
    }
    int getSalary(){
        return salary;
    }
    void increaseSalry(int value){
        if(value>0){
            salary+=value;
        }
    }
    int getEmployeecount(){
        return employeecount;
    }
    void display(){
        System.out.print(name+" "+salary+" "+COMPANY);
    }

}
public class oops4 {
    public static void main(String[] args){
        Employee1 e1=new Employee1("tom",180000);
        Employee1 e2=new Employee1("pika",150000);
e1.display();
    }
}
