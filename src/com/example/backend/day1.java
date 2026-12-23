package com.example.backend;
import java.util.*;

public class day1 {
    public static void main(String[] args){

//        Scanner sc=new Scanner(System.in);
//        System.out.print("enter the 1 value: ");
//        double num1=sc.nextDouble();
//        System.out.print("enter the 2 value: ");
//
//        double num2=sc.nextDouble();
//        System.out.print("enter the operator: ");
//
//        String operator=sc.next();
//        if (operator.equals("+")) {
//            System.out.print(num1+num2);
//        }
//        else if(operator.equals("-")) {
//            System.out.print(num1-num2);
//        }
//        else if(operator.equals("*")) {
//            System.out.print(num1*num2);
//        }
//        else if(operator.equals("/")) {
//            if (num2 == 0) {
//                System.out.println("Cannot divide by zero");
//            } else {
//                System.out.println(num1 / num2);
//            }
//
//        }
//        else{
//            System.out.print("Invalid operator");
//        }

//        JVM runs your Java program. JRE is JVM plus the libraries needed to run. JDK is JRE plus tools like javac
//        for(int i=0;i<5;i++){
//            for(int j=5-i;j>1;j--){
//                System.out.print(" ");
//
//            }
//            for (int j = 0; j <= i; j++) {
//                System.out.print("* ");
//            }
//
//            System.out.println();
//        }
//        int prev=0;
//        int curr=1;
//        int sum=0;
//        for(int i=0;i<5;i++){
//            System.out.print(prev + " ");
//
//            sum=prev+curr;
//            prev=curr;
//            curr=sum;
//        }

////        System.out.print(isPrime(10));
//int [] arr={1,2,3,4,5};
//int l=0;
//int r=arr.length-1;
//while(l<r){
//    int temp=arr[l];
//    arr[l]=arr[r];
//    arr[r]=temp;
//    l++;
//    r--;
//}
//System.out.println(Arrays.toString(arr));
//int max=arr[0];
//int sum=0;
//for(int i=0;i<arr.length;i++){
//    sum+=arr[i];
//    if(max<arr[i]){
//        max=arr[i];
//    }
//}
//System.out.println("max: "+max);
//System.out.println("sum: "+sum);
//String s="i love java";
//String [] arr=s.split(" ");
////System.out.print(palindrome(s));
//int count_v=0;
//for(int i=0;i<arr.length;i++){
//    if(Objects.equals(arr[i], "a") || Objects.equals(arr[i], "e")
//    ||Objects.equals(arr[i], "i")||Objects.equals(arr[i], "o")||Objects.equals(arr[i], "u")  ){
//        count_v++;
//    }
//}
//System.out.print(count_v);
//for(int i=arr.length-1;i>=0;i--) {
//    System.out.print(arr[i]+" ");
//}
//        String s="silent";
//        String s1="listen";
//
//
//        char[] arr=s.toCharArray();
//        char[] arr1=s1.toCharArray();
//        Arrays.sort(arr);
//        Arrays.sort(arr1);
//
//        boolean a=Arrays.equals(arr,arr1);
//        System.out.print(a);

        boolean hi = new String("hi").equals("hi");
        System.out.print(hi);



    }
//    static boolean isPrime(int n) {
//        if(n<2) return false;
//
//        for (int i = 2; i*i< n; i++) {
//            if (n%i == 0) {
//                return false;
//            }
//        }
//        return true;
//    }
//    static boolean palindrome(String s){
//        String s1=s.toLowerCase().trim();
//        String[] arr=s1.split("");
//
//        int l=0;
//        int r=arr.length-1;
//        while(l<r){
//            if(!Objects.equals(arr[l], arr[r])){
//                return false;
//            }
//            else{
//                r--;
//                l++;
//            }
//        }
//        return true;
//    }
}
