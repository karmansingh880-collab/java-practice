//package poki;
//import java.util.*;
//
//public class day3_rev {
//    public static void main(String[] args) {
////    int[] arr={1,1,1,1,2};/
//
////    int j=1;
////    int count=1;
////        System.out.print(removeDuplicates(arr));
//
////        Deque<Integer> stack=new ArrayDeque<>();
////        String r="1432219";
////        char[] arr=r.toCharArray();
////        String k=r.back
////
////
////        int m=3;
////        for(int i=0;i<arr.length;i++){
////            int d=arr[i]-'0';
////            while(!stack.isEmpty() && m>0){
////                 d=arr[i]-'0';
////                if(stack.peek()>=d){
////                    stack.pop();
////                    stack.push(d);
////                    m--;
////                }else{
////                    stack.push(d);
////                }
////                i++;
////            }
////            stack.push(d);
////        }
////        System.out.print(stack);
//        String s = "3[a2[c]]";
//        char[] arr = s.toCharArray();
//
//
//    }static char check(int[] arr) {
//        for (int i = 0; i < arr.length; i++){
//        Deque<Character> stack = new ArrayDeque<>();
//        int d = 0;
//        if (Character.isDigit(arr[i])) {
//            d = arr[i] - '0';
//            i++;
//            int j = 0;
//            int k = 0;
//            while (d > 0) {
//                if (arr[i] == '[') {
//                    j = i;
//                    stack.push((char) arr[i]);
//                    i++;
//                }
//                System.out.print(arr[i]);
//                i++;
//                if (stack.peek() == '[' && arr[i] == ']') {
//                    d--;
//                    k = i;
//                    i = j;
//                }
//            }
//            if (d == 0) {
//                i = k;
//            }
//        }
//    }
//
//    static char check2(int[] arr) {
//         {
//
//
//            } else {
//                System.out.print(arr[i]);
//            }
//        }
//
//
////    for(int i=1;i<arr.length;i++){aaaaaaa
////        if(arr[i]==arr[i-1]){
////            count+=1;
////        }
////        else{
////            count=1;
////        }
////        if(count<=2){
////            arr[j]=arr[i];
////        }
////    }
////    System.out.print(Arrays.toString(arr));
//    }
//
//
//
//
////    public static int removeDuplicates(int[] arr) {
////        if (arr.length <= 2) return arr.length;
////        int j = 2;                          // first 2 elements are always kept
////        for (int i = 2; i < arr.length; i++) {
////            if (arr[i] != arr[j - 2]) {     // not a 3rd copy
////                arr[j] = arr[i];
////                j++;
////            }
////        }
////        return j;
//
//    }
//
