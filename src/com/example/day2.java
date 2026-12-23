package com.example.daytwo;

class Workshop{
    int capacity;
    private int bookedSeats = 0;
    Student bookedBy;

    Workshop(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be at least 1");
        }
        this.capacity = capacity;
    }

    boolean hasSeat() {
        return bookedSeats<capacity;
    }

    int getBookedSeats() {
        return bookedSeats;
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


class Student {
    String name;


    Student(String studentName) {
        this.name=studentName;
    }
}



public class day2 {
    public static void main(String[] args){
        Student asha = new Student("Asha");
        Student kabir=new Student("kabir");
        Workshop workshop = new Workshop(0);

        workshop.bookSeat(asha);
        System.out.println("Kabir cancels Asha's seat: " + workshop.cancelSeat(kabir));
        System.out.println("Asha cancels her seat: " + workshop.cancelSeat(asha));
        System.out.println("Kabir cancels Asha's seat: " + workshop.cancelSeat(kabir));
        System.out.println("Seats booked after cancellation: " + workshop.getBookedSeats());        System.out.println("Asha tries to cancel again: " + workshop.cancelSeat(asha));
        System.out.println("Kabir tries booking again: " + workshop.bookSeat(kabir));
        System.out.println("Kabir cancels Asha's seat: " + workshop.cancelSeat(kabir));
    }
}
