//package com.example;
//class Student{
//    private String name;
//    private int marks;
//    private int age;
//
//    public void stname(String name,int age,int marks){
//        this.name=name;
//        this.age=age;
//        this.marks=marks;
//
//    }
//    public void getname(){
//        System.out.println("Name: "+name);
//        System.out.println("Age: "+age);
//        System.out.println("Marks: "+marks);
//    }
//
//}
//
//public class prac13 {
//    public static void main(String[] args){
//    Student s1=new Student();
//    s1.stname("karman",24,89);
//    s1.getname();
package com.example;
import java.util.Arrays;

import java.lang.reflect.Array;

public class prac13{
    public static void main(String[] args){
        int[] arr={1,1,2,4,3,2,1};
        int[] new_arr=new int[arr.length];
        int insert=1;
        new_arr[0]=arr[0];

        for(int i=0;i<arr.length-1;i++){
            for(int j=0;j<arr.length-1;j++){
                if (arr[i]!=arr[j]){
                    new_arr[insert]=arr[j];
                    insert++;
                    i++;

                }
            }
        }System.out.print(Arrays.toString(new_arr));
    }
}