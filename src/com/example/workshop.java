package com.example;

public class workshop {

    static class Student{
        String name;
    }

    static class Workshop{
        int capacity=1;
        int bookedSeats=0;
        Student bookedBy;

        boolean hasSeat() {
            return bookedSeats<capacity;
        }

        boolean bookSeat(Student student){
            if(hasSeat()==true){
                bookedSeats++;
                bookedBy=student;
                return true;
            }
            return false;
        }

        boolean cancelSeat(Student student){
            if(bookedBy != null && bookedBy == student){
                bookedSeats--;
                bookedBy=null;
                return true;
            }
            return false;
        }
    }


    public static void main(String[] args) {
        Workshop workshop = new Workshop();

        Student asha = new Student();
        asha.name = "Asha";
        Student kabir = new Student();
        kabir.name = "kabir";

        workshop.bookSeat(asha);
        System.out.println("Kabir cancels Asha's seat: " + workshop.cancelSeat(kabir));
        System.out.println("Asha cancels her seat: " + workshop.cancelSeat(asha));
        System.out.println("Seats booked after cancellation: " + workshop.bookedSeats);
        System.out.println("Asha tries to cancel again: " + workshop.cancelSeat(asha));
        System.out.println("Kabir tries booking again: " + workshop.bookSeat(kabir));

    }
}
