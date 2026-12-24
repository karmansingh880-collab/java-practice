
package com.example.backend;
import java.util.*;

import static com.example.backend.Repository.max;

class ObjectBox { Object item; }

        // compiles, then crashes: ClassCastException
        class Repository<T> {
            private final HashMap<Integer, T> items = new HashMap<>();

            void save(int id, T item) {
//                 TODO 1: put it in the map
                items.put(id,item);

            }

            int count() {
                // TODO 2: how many items are there?
                return items.size();
            }
            T findById(int id) throws ItemNotFoundException {
                // TODO 1: if the id isn't in the map, throw with the id in the message
                if(!items.containsKey(id)){
                    throw new ItemNotFoundException("id is not in the items");
                }
                // TODO 2: otherwise return the item
                return items.get(id);
            }

            boolean delete(int id) {
                // TODO 3: same idea as cancel in Show
                return items.remove(id)!=null;
            }
            static <T extends Comparable<T>> T max(T[] items) {
                T max = items[0];
                for (T i : items) {
                    if (i.compareTo(max)>0){ max = i;}      // error: > works only on numbers
                }
                return max;
            }

        }
        class ItemNotFoundException extends Exception{
    ItemNotFoundException(String message){
        super(message);
    }

        }
abstract class Employee {
    private String name;

    abstract double calculatePay();

    Employee(String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }


    @Override
    public String toString() {
        return "Employee{" + name + ":" + calculatePay() + "}";
    }
}

class Fulltime extends Employee {
    private double salary;

    Fulltime(String name, double salary) {
        super(name);

        if (salary < 0) {
            throw new IllegalArgumentException(
                    "Salary cannot be negative: " + salary
            );
        }

        this.salary = salary;
    }

    @Override
    double calculatePay() {
        return salary;
    }
}

class Freelancer extends Employee {
    private int hours, rate;

    Freelancer(String name, int hours, int rate) {
        super(name);

        if (hours <= 0 || rate <= 0) {
            throw new IllegalArgumentException(
                    "Values cannot be negative or zero"
            );
        }

        this.hours = hours;
        this.rate = rate;
    }

    @Override
    double calculatePay() {
        return hours * rate;
    }
}

public class day10 {
    public static void main(String[] args) {

        Repository<Employee> staff = new Repository<>();
        staff.save(1, new Fulltime("tom", 12000));
        staff.save(2, new Freelancer("mike", 5, 300));
        System.out.println(staff.count());

        Repository<String> cities = new Repository<>();
        cities.save(1, "Mohali");
        System.out.println(cities.count());

//        Employee[] emp = new Employee[3];
//
//        try {
//            emp[0] = new Fulltime("tom", 12000);
//        } catch (IllegalArgumentException e) {
//            System.out.println("Rejected: " + e.getMessage());
//        }
//
//        try {
//            emp[1] = new Freelancer("mike", 5, 300);
//        } catch (IllegalArgumentException e) {
//            System.out.println("Rejected: " + e.getMessage());
//        }
//
//        try {
//            emp[2] = new Fulltime("sara", -1);
//        } catch (IllegalArgumentException e) {
//            System.out.println("Rejected: " + e.getMessage());
//        }
//
//        double total = 0;
//
//        for (Employee i : emp) {
//            if (i != null) {
//                System.out.println(i);
//                total += i.calculatePay();
//            }
//        }
//
//        System.out.println("Total Pay: " + total);
        System.out.println(max(new Integer[]{4, 9, 2}));
        System.out.println(max(new String[]{"sql", "java", "git"}));
//        System.out.println(max(new Seat[]{new Seat('A', 1)}));     // read this error, then delete the line
    }
}
