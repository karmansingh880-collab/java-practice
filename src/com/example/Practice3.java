////package com.example;
////import java.util.Scanner;
////
////public class Practice3 {
////    public static void main(String[] ags){
////        Scanner sc=new Scanner(System.in);
////        for(int i=1;i<=5;i++){
////
////            for(int j=1;j<=i;j++){
////                System.out.print(i);
////            }
////            System.out.println();
//////
////        }
////
////    }
////}
////
////package com.example;
////import java.util.Scanner;
////
////public class Practice3 {
////    public static void main(String[] ags){
////        for(int i=1;i<=5;i++){
////            for(int j=i;j<=5;j++){
////                System.out.print(j);
////            }
////            System.out.println();
////        }
////        }
////    }
//
//package com.example;
////public class Practice3{
////    public static void main(String[] ags){
////        int[] arr={1,1,2,2,3,4,4,1};
////
////        for(int i=0;i<arr.length;i++){
////            boolean dupl=false;
////
////            for(int j=0;j<i;j++){
////                if (arr[i]==arr[j]){
////                    dupl=true;
////                    break;
////                }
////
////                }if(!dupl){
////                System.out.print(arr[i] + " ");
////            }
////            }
////        }
////
////    }
//import java.util.Arrays;
////import java.util.Scanner;
////public class Practice3 {
////    public static void main(String[] ags){
////        int[] arr={1,2,3,4,5};
////
////        int temp = arr[arr.length - 1];
////        for(int i = arr.length - 1; i > 0; i--){
////
////            arr[i]=arr[i-1];
////
////        }arr[0] = temp;
////
////        System.out.println(Arrays.toString(arr));
//import java.util.Scanner;
//import java.util.Arrays;
//public class Practice3 {
//    public static void main(String[] ags){
//        Scanner sc=new Scanner(System.in);
//
//        System.out.print("enter the number");
//        int num=sc.nextInt();
//
//        System.out.print("enter the index to add");
//        int insert=sc.nextInt();
//
//        int[] arr={10,20,30,40,50};
//
//        int[] new_arr=new int[arr.length+1];
//
//        for(int i=0;i<insert;i++) {
//            new_arr[i] = arr[i];
//        }
//        new_arr[insert]=num;
//
//        for(int j=insert;j<arr.length;j++){
//            new_arr[j+1]=arr[j];
//        }
//        System.out.print(Arrays.toString(new_arr));
//    }
//}
//
//package com.example;
//
//import java.util.Arrays;
//
//public class Practice3{
//    public static void main(String[] ags){
//        int[] arr={1,2,3,4,50};
//        int[] new_arr=new int[arr.length];
//        new_arr[0]=arr[arr.length-1];
//
//        for (int i=0;i<arr.length-1;i++){
//            new_arr[i+1]=arr[i];
//
//        }
//        System.out.print(Arrays.toString(new_arr));
//    }
//}
//package com.example;
//
//import java.util.Arrays;
//
//public class Practice3 {
//    public static void main(String[] ags){
//        int[] arr = {1, 5, 2, 2, 1, 3, 2, 5, 5};
//        int[] new_arr=new int[arr.length-1];
//
//        for(int i=0;i<arr.length;i++){
//            if (new_arr[i]!=arr[i]){
//                new_arr[i]=
//            }
//        }
//    }
//
//}
//package com.example;
//import java.util.Scanner;
//
//public class Practice3 {
//
//    public static void main(String[] args) {
//        Scanner scan = new Scanner(System.in);
//        int i = scan.nextInt();
//        String s=scan.nextLine();
//        double d=scan.nextDouble();
//
//
//
//        System.out.println("String: " + s);
//        System.out.println("Double: " + d);
//        System.out.println("Int: " + i);
//        scan.close();
//    }
//
//}

//package com.example;
//
//public class Practice3 {
//    public static void main(String[] args){}
//    int[] arr={7,1,5,3,6,4};
//    int min=0;
//    int maxProfit=0;
//    int k= arr.length-1;
//    for(int i=0;i<k;i++){
//
//    }
//
//}

