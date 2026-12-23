//package com.example.dsa;
//
//public class prac2 {
//    public static void main(String[] args) {
//
//        int[] arr = {5,10,20,20};
//
//        int max = Integer.MIN_VALUE;
//        int secMax = Integer.MIN_VALUE;
//
//        for(int i = 0; i < arr.length; i++){
//
//            if(arr[i] > max){
//                secMax = max;
////                max = arr[i];
////            }
////            else if(arr[i] > secMax && arr[i] != max){
////                secMax = arr[i];
////            }
////        }
////
////        System.out.println(secMax);
////    }
////}
////
////package com.example.dsa;
////import java.util.Arrays;
////
////public class prac2 {
////    public static void main(String[] args) {
////        int[] arr = {0,2,0,4,5,0};
////        int left=0;
////        int insert=0;
////
////        for(int right=0;right<arr.length;right++){
////            if(arr[right]!=0){
////                int temp=arr[left];
////                arr[left]=arr[right];
////                arr[right]=temp;
//////                insert=arr[left];
////                left++;
////            }
////        }System.out.print(Arrays.toString(arr));
////    }
////}
//
//
//
//package com.example.dsa;
//import java.lang.String;
//class Employee{
//    int id;
//    String name;
//    static String company="Google";
//    Employee(int id, String name){
//        this.id=id;
//        this.name=name;
//    }
//    void display(){
//        System.out.println(id + " " + name + " " + company);
//    }
//}

//public class prac2 {
//    public static void main(String[] args) {
//
//        Employee e1 = new Employee(1, "Karman");
//        Employee e2 = new Employee(2, "Rahul");
//
//        e1.display();
//        e2.display();
//    }
//}

//package com.example.dsa;
//class Number{
//    static int cube(int n){
//        return n*n*n;
//    }
//}
//
//public class prac2{
//    public static void main(String[] ags){
//        System.out.print(Number.cube(5));
//    }
//}
package com.example.dsa;

class Block {

    static {
        System.out.println("hello");
    }

    static {
        System.out.println("working");
    }
}

public class prac2 {

    public static void main(String[] args) {

        Block b = new Block();

        System.out.println("on phone");
    }
}