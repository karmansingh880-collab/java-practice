//package com.example;
////////
//class Parent {
//    int value = 10;
//
//    void display() {
//        System.out.println("Parent");
//    }
//}
//
//class Child extends Parent {
//    int value = 20;
//
//    @Override
//    void display() {
//        System.out.println("Child");
//    }
//
//    void test() {
//        System.out.println(value);
//        System.out.println(super.value);
//
//        display();
//        super.display();
//    }
//}
//
//public class Main {
//    public static void main(String[] args) {
//        Child c = new Child();
//        c.test();
//    }
//}
//Output:
//        1.20
//        2.10
//        3.child
//        4.child
//
//Why: it overide the parent clss to use child only for display in test
//value =
//        super.value =10
//display() =child
//        super.display() =child
//
////////import javax.swing.*;
////////
//////class Vehicle{
//////    String brand;
//////    int speed;
//////
//////    void start(){
//////        System.out.println("vehicle started");
//////    }
//////    void display(){
//////        System.out.println("car: "+ brand +" and speed is "+speed +" doors are");
//////    }
//////}
//////class Car extends Vehicle{
//////    int number_of_doors;
//////    Car(){}
//////    void opendoor(){
//////        System.out.println("car door open");
//////    }
//////    void closeddoor() {
//////        System.out.println("car door closed");
//////    }
//////    void display(){
//////        System.out.println("car: "+ brand +" and speed is "+speed +" doors are"+ number_of_doors);
//////    }}
//////
/////////
//////////
////////class A {
////////    A() {
////////        System.out.println("A");
////////    }
////////}
////////
////////class B extends A {
////////    B() {
////////        System.out.println("B");
////////    }
////////}
////////
////////class C extends B {
////////    C() {
////////        System.out.println("C");
////////    }
////////}
////////
////////public class Main {
////////    public static void main(String[] args) {
////////        C obj = new C();
////////    }
////////}
//////////OUPUT- A
//////////B
//////////        C
//////////
//////////A will scecute first
////////
////////class Parent {
////////
////////    int x = 10;
////////
////////    void show() {
////////        System.out.println("Parent");
////////    }
////////}
////////
////////class Child extends Parent {
////////
////////    int x = 20;
////////
////////    void show() {
////////        System.out.println("Child");
////////    }
////////
////////    void test() {
////////        System.out.println(x);
////////        System.out.println(super.x);
////////
////////        show();
////////        super.show();
////////    }
////////}
//////////
//////////20
//////////10
//////////child
//////////parent
////////
////////
//////////this takes properties of same class
//////////super gives parent properties or superclass to child or subclass
////////
//////////show is for child class
//////////super.show() is for parent class
////////
////////
//////////super work implictiy if child constructor dont explicity
////////
////////class Parent {
////////
////////    Parent() {
////////        System.out.println("P");
////////    }
////////
////////    void show() {
////////        System.out.println("Parent show");
////////    }
////////}
////////
////////class Child extends Parent {
////////
////////    Child() {
////////        super();
////////        System.out.println("C");
////////    }
////////
////////    @Override
////////    void show() {
////////        System.out.println("Child show");
////////    }
////////}
////////
////////public class Main {
////////    public static void main(String[] args) {
////////
////////        Parent p = new Child();
////////
////////        p.show();
////////    }
////////}
////////
//////////child show child executed becasue of override
////////
//////public class oops7 {
//////    public static void main(String[] args) {
//////        Car c = new Car();
//////        c.brand = "toyata";
//////        c.speed = 55;
//////        c.number_of_doors=4;
//////        c.start();
//////        c.display();
//////        c.opendoor();
//////
//////
//////    }
//////}
////class Animal {
////    Animal() {
////        System.out.println("Animal constructor");
////    }
////
////    void sound() {
////        System.out.println("Animal sound");
////    }
////}
////
////class Dog extends Animal {
////    Dog() {
////        System.out.println("Dog constructor");
////    }
////
////    @Override
////    void sound() {
////        System.out.println("Dog bark");
////    }
////}
////
////public class oops7 {
////    public static void main(String[] args) {
////        Animal a = new Dog();
////        a.sound();
////
////
//////        animal constructor
//////        dog construcotr
//////         print Dog bark as this override the parent class
//////        Animla will first
////    }
////}
