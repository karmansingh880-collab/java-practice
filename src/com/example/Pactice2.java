////package com.example;
////
////class Pactice2{
////    public static void main(String[] args){
////        int sum=0;
////        for(int i=0;i<=50;i++){
////            sum=sum+i;
////               }
////        System.out.print(sum);
////    }
////}
//package com.example;
//import java.util.Scanner;
//
//class Pactice2{
//    public static void main(String[] args){
//        System.out.print("give the number");
//        int count=0;
//        Scanner sc= new Scanner(System.in);
//        int num=sc.nextInt();
//        for (;num!=0;num=num/10){
//            count++;
//
//
//        }
//        System.out.print(count);
//    }
//}


//package com.example;
//import java.util.Scanner;
//
//class Pactice2{
//    public static void main(String[] ags){
//        Scanner sc= new Scanner(System.in);
//        System.out.println("enter the number to reverse: ");
//        int num=sc.nextInt();
//        int reverse=0;
//        for(;num!=0;num=num/10){
//            int digit=num%10;
//            reverse=reverse*10+digit;
//
//        }
//        System.out.println("Reverse = " + reverse);
//        sc.close();
//
//
//    }
//}


//
//package com.example;
//import java.util.Scanner;
//
//class Pactice2{
//    public static void main(String[] args){
//        Scanner sc=new Scanner(System.in);
//        System.out.print("enter the number to rever");
//        int num=sc.nextInt();
//        int reverse=0;
//
//        for(;num!=0;num/=10){
//            int digit= num%10;
//            reverse=reverse*10+digit;
//        }
//        System.out.print(reverse);
//        sc.close();
//    }
//}

//package com.example;
//import java.util.Scanner;
//
//class Pactice2{
//    public static void main(String[] ags){
//        Scanner sc=new Scanner(System.in);
//        System.out.print("enter the number");
//        int num=sc.nextInt();
//
//        int original=num;
//        int reverse=0;
//        while(num>0){
//            int digit=num%10;
//            reverse=reverse*10+digit;
//            num/=10;
//        }
//        if (original==reverse){
//            System.out.print("palindrome");
//        }
//        else
//            System.out.print("not palindrome");
//
//    }
//}

//
//package com.example;
//import java.util.Scanner;
//
//class Pactice2 {
//    public static void main(String[] ags) {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("enter the number");
//        int num = sc.nextInt();
//
//        boolean isPrime=true;
//
//        for (int i = 2; i <= num-1; i++) {
//            if (num / i == 0) {
//                isPrime=false;
//                break;
//
//            }
//        }
//        if (num <= 1) {
//            System.out.print("not prime");
//        } else if (isPrime) {
//            System.out.print("prime");
//        } else {
//            System.out.print("not prime");
//        }
//}
//}

package com.example;
import java.util.Scanner;

class Pactice2 {
    public static void main(String[] ags) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the number");
        int num = sc.nextInt();
        int mul = 1;


        for (int i = 2; i <= num; i++) {
            mul *= i;
        }
        System.out.print("factor is" + mul);
    }
}