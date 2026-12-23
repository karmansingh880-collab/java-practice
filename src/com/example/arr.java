////package com.example;
////
////public class arr {
////    public static void main(String[] ags) {
////        int[] num = {10, 20, 50, 70, 40};
////
////        int m = 0;
////        int n = -1;
////
////        for (int i = 1; i < num.length; i++) {
////
////            if (num[i] > num[m]) {
////                n = m;
////                m = i;
////            }
////            else if (n == -1 || (num[i] > num[n] && i != m)) {
////                n = i;
////            }
////        }
////
////        System.out.println("Largest = " + num[m]);
////        System.out.println("Second Largest = " + num[n]);
////    }
////}
//
//public class ReverseArray {
//    public static void main(String[] args) {
//        int[] arr = {1, 2, 3, 4, 5};
//
//        int start = 0;
//        int end = arr.length - 1;
//
//        while (start < end) {
//            int temp = arr[start];
//            arr[start] = arr[end];
//            arr[end] = temp;
//
//            start++;
//            end--;
//        }
//
//        for (int num : arr) {
//            System.out.print(num + " ");
//        }
//    }
//}
