package com.example;
import java.util.Arrays;
import java.util.Scanner;


//1) Pattern: traversal
//Time Complexity:o(n)
//public class prac12{
//    public static void main(String[] args){
//        int[] arr={10,20,80,40,50};
//        int max=0;
//        for (int i=0;i<arr.length;i++){
//            if(arr[max]<arr[i]){
//                max=i;
//            }
//        }System.out.print(arr[max]);
//    }
//}

//2) Pattern: search
//Time Complexity:o(n)

import java.util.Scanner;

//public class prac12{
//    public static void main(String[] args){
//        int[] arr={5,2,9,4,7};
//
//        Scanner sc=new Scanner(System.in);
//        System.out.print("enter the target: ");
//        int target=sc.nextInt();
//
//        boolean found=false;
//        for(int i=0;i<arr.length;i++){
//            for(int j=i+1;j<arr.length;j++){
//                if(arr[i]+arr[j]==target){
//                    System.out.println("targets are "+arr[i]+" and "+arr[j]);
//                    found=true;
//                }
//            }
//        }
//
//        if(!found){
//            System.out.println("no pair found");
//        }
//
//        sc.close();
//    }
//}

//3) Pattern: two pointer
//Time Complexity:o(n)
//public class prac12 {
//    public static void main(String[] args) {
//        int[] arr = {1, 2, 3, 2, 1};
//        boolean palindrome = true;
//        int left = 0;
//        int right = arr.length - 1;
//        while (left < right) {
//            if (arr[left] == arr[right]) {
//                left++;
//                right--;
//            }
//            else{
//                palindrome=false;
//                break;
//            }
//        }
//        if (palindrome) {
//            System.out.print("palindrome");
//        } else {
//            System.out.print("no palindrome");
//        }
//    }
//}

//4) Pattern: two pointer

//Time Complexity:o(n)
//public class prac12{
//    public static void main(String[] ags){
//        int[] arr={0,2,0,4,5,0};
//
//        int right=0;
//        int[] new_arr= new int[arr.length];
//        int insert=0;
//        while(right<arr.length-1){
//            if(arr[right]!=0) {
//                new_arr[insert] = arr[right];
//                insert++;
//                right++;
//            }
//
//            else if(arr[right]==0)  {
//                right++;
//
//            }
//        }
//        System.out.print(Arrays.toString(new_arr));
//
//    }
//}
//5) Pattern: two pointer

//Time Complexity:o(n)
//public class prac12{
//    public static void main(String[] ags){
//        int[] arr={1,2,3,4,5};
//        int right=0;
//        int[] new_arr=new int[arr.length];
//        new_arr[right]=arr[arr.length-1];
//
//        while(right<arr.length-1){
//
//            new_arr[right+1]=arr[right];
//            right++;
//        }
//        System.out.print(Arrays.toString(new_arr));
////    }}
//6) Pattern: two pointer
//shift-right to left
//Time Complexity:o(n)
public class prac12{
    public static void main(String[] args) {
        int[] arr = {10,20,30,40,50};
        int[] new_arr=new int[arr.length+1];
        int right=arr.length;
        int k=2;
        new_arr[2]=99;



        for(int i=5;i>k;i--) {
            new_arr[right] = arr[right - 1];
            right--;
        }
        for(int j=k-1;j>=0;j--){
            new_arr[k-1]=arr[k-1];
            k--;
            }

        System.out.print(Arrays.toString(new_arr));



        }

    }








