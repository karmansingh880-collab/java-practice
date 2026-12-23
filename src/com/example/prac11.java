package com.example;

//class Student{
//    static int count=0;
//
//    Student(){
//        count++;
//    }
//    void display(){
//        System.out.print("total=" + count);
//    }
//
//}
//
//public class prac11 {
//    public static void main(String[] ags){
//        Student s1=new Student();
//        Student s2=new Student();
//        Student s3=new Student();
//
//        s3.display();
//
//
//    }
//}
//class Student{
//    int id;
//    String name;
//
//    Student(int id, String name){
//        this.id=id;
//        this.name=name;
//    }
//    void display(){
//        System.out.print(name+" "+id);
//    }
//}
//public class prac11{
//    public static void main(String[] ags){
//        Student s1=new Student(101,"karman");
//
//        s1.display();
//    }
//}
import java.util.Scanner;
public class prac11{
    public static void main(String[] ags){
//        StringBuilder sb = new StringBuilder("karman");
//        sb.reverse();
//        System.out.print(sb);

        System.out.print("enter the word to chcek");
        Scanner sc=new Scanner(System.in);
        String m=sc.nextLine();
        StringBuilder sb=new StringBuilder(m);
        sb.reverse();
        if (m.equals(sb.reverse().toString())){
            System.out.print("palindrome");
        }
        else{
            System.out.print("not palindrome");
        }
    }
}