//package com.example.backend;
//import java.awt.*;
//import java.util.*;
//
//final class Seat{
//    private final char row;
//    private final int number;
//
//    Seat(char row, int number)  {
//        this.row = row;
//        if (number<1){
//            throw new IllegalArgumentException("Number cannot be less than 1: ");
//
//        }
//        this.number = number;
//    }
//    @Override
//    public String toString() {
//        return "Point(" + row + ", " + number + ")";
//    }
//
//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;                    // a
//        if (!(o instanceof Seat p)) return false;     // b
//        return row == p.row && number == p.number;                   // c
//    }
//    @Override
//    public int hashCode() {
//        return Objects.hash(row, number);
//    }
//}
//class SeatAlreadyBookedException extends Exception {
//    // TODO 1: constructor, same as InsufficientBalanceException
//    SeatAlreadyBookedException(String message) {
//        super(message);
//    }
//}
//
//class Show {
//    private final HashMap<Seat, String> bookings = new HashMap<>();
//
//    void book(Seat seat, String name) throws SeatAlreadyBookedException {
//        // TODO 2: if the seat is already booked, throw with a message like "A1 is already booked"
//        if(bookings.containsKey(seat)){
//            throw new SeatAlreadyBookedException("Seat is already booked");
//        }
//        // TODO 3: save the booking
//        bookings.put(seat,name);
//    }
//
//    boolean cancel(Seat seat) {
//        return bookings.remove(seat) != null;
//    }
//}
//
//
//public class day9 {
//    int count = 5;
//    static int total = 10;
//
//    public static void main(String [] args){
////        Show show = new Show();
////        try {
////            show.book(new Seat('A', 1), "Ravi");
////            System.out.println("Ravi booked");
////            show.book(new Seat('A', 1), "Asha");
////            System.out.println("Asha booked");
////        } catch (SeatAlreadyBookedException e) {
////            System.out.println("Failed: " + e.getMessage());
////        }
////        System.out.println(show.cancel(new Seat('A', 1)));
////        System.out.println(show.cancel(new Seat('A', 1)));
//        System.out.println(total);                  // 1
//        System.out.println(count);                  // 2
//        System.out.println(new Counter().count);    // 3
//    }
//}
//
