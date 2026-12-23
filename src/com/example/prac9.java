package com.example;
import java.util.Arrays;

//class Work{
//    static int count=0;
//
//    Work(){
//        count++;
//    }
//    void cou(){
//        System.out.print(count);
//    }
//}
//
//public class prac9 {
//    public static void main(String[] ags){
//    Work s1=new Work();
//    Work s2=new Work();
//    s2.cou();
//
//}
//}

//class Sq{
//    void display(int n){
//        System.out.print(n*n);
//    }
//    static{
//        System.out.print("Square Number: ");
//    }
//    int id;String name;
//
//    static String company="amazon";
//    Sq(int id,String name) {
//        this.id = id;
//        this.name = name;
//    }
//    void display(){
//        System.out.print(id+" "+name+"  "+company);
//    }
//}
//
//public class prac9{
//    public static void main(String[] ags){
//        Sq s1=new Sq(2,"kamran");
//        s1.display();
//    }
//}
//public class prac9 {
//    public static void main(String[] args) {
//
//        int[] arr = {1,2,3};
//
//        for(int i = 0; i < arr.length; i++) {      // start
//
//            for(int j = i; j < arr.length; j++) {  // end
//
//                for(int k = i; k <= j; k++) {      // print
//                    System.out.print(arr[k] + " ");
//                }
//
//                System.out.println();
//            }
//        }
//    }
//}

import java.util.Scanner;

public class prac9{
    public static void main(String[] ags){
        int[] arr={2,1,3,4,5,1};
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the value to find");
        int k=sc.nextInt();
        int sum=0;

        for(int i=0;i< k;i++) {
            sum = sum + arr[i];
        }


            int max=sum;
        for(int m=0;m< arr.length-k;m++){
            sum=sum-arr[m]+arr[m+k];

            if(sum > max){
                max = sum;

        }
    }System.out.print(max);
}}