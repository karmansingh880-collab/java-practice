package com.example.backend;
import java.util.*;

//interface Greeting{String greet(String name);}
//class HelloGreeting implements Greeting{
//    public String greet(String name){return "Hello "+name;}
//}
//@FunctionalInterface interface Calculator{
//     int calc(int a,int b);
//}
enum Orderstatus {
    PLACED, PAID, SHIPPED, DELIVERED, CANCELLED;

    boolean canMoveTo(Orderstatus next) {
        return switch (this) {
            case PLACED -> next == PAID || next == CANCELLED;
            case PAID -> next == SHIPPED || next == CANCELLED;
            case SHIPPED -> next == DELIVERED;
            case DELIVERED -> false;
            case CANCELLED -> false;
        };
    }
}

interface Labeled { String label(); }
enum roles implements Labeled{ADMIN, MANAGER, USER;

    @Override
    public String label() {
        return name().toLowerCase();
    }

}




public class day3 {
    public static void main(String[] args) {
////        Greeting g=new HelloGreeting();
//        Calculator add = (a, b) -> a + b;
//        Calculator sub = (a, b) -> a - b;
//        Calculator mul = (a, b) -> a * b;
//        Calculator div = (a, b) -> a / b;
//        System.out.println("Add: "+add.calc(10,5));
//        System.out.println("Sub: "+sub.calc(10,5));
//        System.out.println("mul: "+mul.calc(10,5));
//        try {
//            System.out.print("div: "+div.calc(10, 0));
//        }
//        catch (Exception e){
//            System.out.println("error try again");
//        }
//        Calculator safeDiv = (a, b) -> {
//            if (b == 0) return 0;
//            return a / b;
//        };
//
//        static void run(String name, Calculator c, int a, int b) {   // outside main
//            System.out.println(name + ": " + c.calc(a, b));
//        }

//        System.out.println(Orderstatus.PLACED.canMoveTo(Orderstatus.PAID));
//        System.out.println(Orderstatus.PLACED.canMoveTo(Orderstatus.DELIVERED));
//        System.out.println(Orderstatus.CANCELLED.canMoveTo(Orderstatus.PAID));
//        System.out.println(Arrays.toString(Orderstatus.values()));
//
//        EnumMap<Orderstatus, Integer> map=new EnumMap<>(Orderstatus.class);
//        Orderstatus[] orders = {
//                Orderstatus.PLACED, Orderstatus.PAID, Orderstatus.PLACED,
//                Orderstatus.SHIPPED, Orderstatus.PAID, Orderstatus.PLACED
//        };
//        for (Orderstatus i : orders) {
//            map.put(i, map.getOrDefault(i, 0) + 1);
//        }
//        System.out.println(map);
        for(Labeled  i:roles.values()){
            System.out.println(i.label());
        }
//        Orderstatus s = Orderstatus.valueOf("paid".toUpperCase());
//        System.out.print(s);
//        HashMap<String, Integer> map=new HashMap<>();
//        String[] langs = {"java", "sql", "java", "git", "java"};
//        for(String i:langs){
//            map.put(i,map.getOrDefault(i,0)+1);
//        }
//        System.out.print(map);

    }
}