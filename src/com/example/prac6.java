//package com.example;
//
//public class prac6 {
//    public static void main(String[] ags){
//        int m=0;
//        int n=-1;
//        int[] arr={12,45,7,89,22};
//        for (int i=0;i<arr.length-1;i++){
//            if (arr[i]>arr[m]){
//                n=m;
//                m=i;
//            } else if (n==-1 || (arr[n]<arr[i] && arr[n]!=arr[m])) {
//                n=i;
//
//            }
//
//        }System.out.println(arr[m]);
//        System.out.println(arr[n]);
//    }
//}

//package com.example;
//
//public class prac6 {
//    public static void main(String[] ags){
//        int[] arr = {1, 2, 3, 4, 5};
//        int  start=0;
//        int end=arr.length-1;
//        while(start<end){
//            int temp=arr[start];
//            arr[start]=arr[end];
//            arr[end]=temp;
//
//            start++;
//            end--;
//        }
//        for (int num:arr){
//            System.out.print(num+ " ");
//        }
//    }
//}

//package com.example;
//
//public class prac6 {
//    public static void main(String[] ags){
//    int count_even=0;
//    int count_odd=0;
//    int[] arr={1,2,3,4,5,6,7};
//    for (int i=0;i<arr.length;i++){
//        if (arr[i]%2==0){
//            count_even+=1;
//        }
//        else
//        {
//            count_odd += 1;
//        }
//    }
//    System.out.println(count_odd);
//    System.out.println(count_even);
//    }
//}

//package com.example;
//import java.util.Scanner;
//
//public class prac6{
//    public static void main(String[] ags){
//        int[] arr = {10, 20, 30, 40, 50};
//        Scanner sc=new Scanner(System.in);
//        System.out.print("enter the number to check");
//        int num=sc.nextInt();
//
//        for(int i=0;i<arr.length;i++){
//            if(arr[i]==num){
//                System.out.printf("%d exits",num);
//            }
//        }
//    }
//}
//package com.example;
//
//public class prac6{
//    public static void main(String[] ags){
//        int pos=0;
//        int[] arr={1,0,2,0,3,4,0};
//        for (int i=0;i<arr.length;i++) {
//            if (arr[i] != 0) {
//                arr[pos] = arr[i];
//                pos++;
//            }
//        }
//            for (int i = pos; i < arr.length; i++) {
//                arr[i] = 0;
//            }
//        for (int num : arr) {
//            System.out.print(num + " ");
//
//
//        }}}

//
//package com. example;
//
//public class prac6 {
//    public static void main(String[] ags) {
//        int[] arr = {1, 2, 3, 2, 4, 5, 1};
//        int new_arr = 0;
//
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] != arr[new_arr]) {
//                arr[new_arr] = arr[i];
//                new_arr++;
//            }
//                    }
//        for (int num : arr) {
//            System.out.print(num + " ");
//
//        }
//    }
//}


//package com. example;
//
//public class prac6 {
//    public static void main(String[] ags){
//        int[] arr={1,2,3};
//        int maxSum = Integer.MIN_VALUE;
//        for (int i = 0; i < arr.length; i++) {
//            int sum = 0;
//            for (int j = i; j < arr.length; j++) {
//                sum += arr[j];
//                maxSum = Math.max(maxSum, sum);
//            }
//        }
//        System.out.println("Max subarray sum: " + maxSum);}
//}

//package com.example;
//import java.util.Scanner;
//
//public class prac6{
//    public static void main(String[] ags){
//        int[] arr={1,5,9,8,7,6};
////
//        int num=16;
//
//        for(int i=0;i<arr.length;i++){
//            for(int j=0;j<=i-1;j++){
//                if (arr[j]+arr[i]==num){
//
//                    System.out.print(arr[i]+ " "+ arr[j]);
//
//
//                }
//            }
//        }
//    }
//}

//package com.example;
//
//public class prac6{
//    public static void main(String[] ags){
//        int[] arr={2,-1,3};
//        for (int i=0;i<arr.length;i++){
//            for(int j=i;j<arr.length;j++){
//                for(int k=i;k<=j;k++){
//                    int sum=0;
//                    System.out.print(arr[k]+" ");
//                    sum+=arr[k];
//
//
//            }System.out.println();
//                System.out.println(sum);}
//        }
//    }
//}



import java.util.Scanner;
//
//public class prac6 {
//    public static void main(String[] args) {
//
//        Scanner sc = new Scanner(System.in);
//
//        int[] arr = new int[4];
//
//        System.out.println("Enter 4 numbers:");
//
//        for (int i = 0; i < arr.length; i++) {
//            arr[i] = sc.nextInt();
//        }
//
//        System.out.println("Array elements are:");
//
//        for (int i = 0; i < arr.length; i++) {
//            System.out.print(arr[i] + " ");
//        }
//
//        sc.close();
//    }
//}


