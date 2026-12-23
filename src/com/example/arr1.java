package com.example;

//public class arr1 {
//    public static void main(String[] ags){
////        int[] nums=new int[5];
//        int[] nums={10,20,30,40,50};
//        int max=0;
////        for(int i=0;i<nums.length;i++){
////            if(nums[max]>nums[i]){
////                max=i;
////            }
//        for(int i=0;i<nums.length;i++){
//            max+=nums[i];
//
//
//
//        }int avg=max/nums.length;
//        System.out.print(avg);
//
//    }
////}
//    import java.util.Scanner;
//public class arr1 {
//    public static void main(String[] ags){
//        Scanner sc=new Scanner(System.in);
//        int[] arr={5,2,9,1,7};
//        System.out.print("enter the target value");
//        int target=sc.nextInt();
//        boolean found=false;
//        for (int i=0;i<arr.length;i++){
//            if(target==arr[i]){
//                System.out.printf("found at %d",i);
//                found=true;
//                break;
//            }}
//            if(!found) {
//            System.out.printf("not found");
//            }
//        }
//    }

//import java.util.Scanner;
//public class arr1 {
//    public static void main(String[] ags){
//        Scanner sc=new Scanner(System.in);
//
//        int[] arr={5,2,9,1,8,10};
//        int[] arr1={1,2,1,3,1,4};
//
//        int count_even=0;
//        int count_odd=0;
//
//        System.out.print("enter the target value");
//        int target=sc.nextInt();
//        int freq=0;
//
//        for(int i=0;i<arr.length;i++){
//            if(arr[i]%2==0){
//                count_even+=1;
//            }
//            else{
//                count_odd++;
//            }
//        }
//        for(int i=0;i<arr1.length;i++){
//            if (target==arr1[i]){
//                freq++;
//            }
//        }
//        System.out.println(count_even);
//        System.out.println(count_odd);
//        System.out.println(freq);
//    }
//}
//import java.util.Scanner;
//import java.util.Arrays;
//public class arr1 {
//    public static void main(String[] ags){
//        int[] arr={0,2,0,4,5,0};
//
//        int left=0;
//        int right=arr.length-1;
//        while (left<right){
//            if (arr[left]==0){
//                if (arr[right]==0){
//                    right--;
//                }
//                else {
//                    int temp = arr[left];
//                    arr[left] = arr[right];
//                    arr[right] = temp;
//                    left++;
//                    right--;
//
//                }
//
//            } else if (arr[left]!=0) {
//                left++;
//            }
//
//        }System.out.print(Arrays.toString(arr));
//    }}