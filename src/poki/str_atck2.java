//package poki;
//import java.util.*;
//
//class Mystack {
//    int[] arr;
//    int top;
//
//    Mystack(int size){
//        arr=new int[size];
//        top=0;
//    }
//
//    void push(int value) {
//        arr[top] = value;
//        top++;
//    }
//
//    int peek() {
//
//        return arr[top-1];
//    }
//
//    int pop() {
//        top--;
//        return arr[top];
//    }
//
//    boolean size = false;
//
//    boolean isEmpty() {
//        return top==0;
//    }
//}
//
//public class str_atck2 {
//    public static void main(String[] args) {
////        int[] arr = {5, 2, 8, 5, 3, 2, 5, 8, 3, 2, 2};
////        HashMap<Integer,Integer> map=new HashMap<>();
////        for(int ar:arr){
////            if(map.containsKey(ar)){
////                map.put(ar,map.get(ar)+1);
////            }
////            else{
////                map.put(ar,1);
////            }
////        }
////        int max_freq=0;
////        int sec_max_freq=0;
////        int answer=-1;
////        int sec_max_answer=-1;
////        for(int a:map.keySet()){
////            if(map.get(a)>max_freq){
////                sec_max_freq=max_freq;
////                max_freq=map.get(a);
////                answer=a;
////            }
////            else if(map.get(a)>sec_max_freq && sec_max_freq!=max_freq){
////                sec_max_freq=map.get(a);
////                sec_max_answer=a;
////            }
////        }
////        System.out.println(answer+":"+max_freq);
////        System.out.println(sec_max_answer+":"+sec_max_freq);
//
////        int[] arr={6, 2, 4, 1, 7, 3, 5, 2};
////        int sum=0;
////        int k=3;
////        int min=Integer.MIN_VALUE;
////        for(int i=0;i<arr.length;i++){
////            if(i<k){
////                sum+=arr[i];
////                min=sum;
////
////            }
////            else if(k<arr.length){
////                sum=sum-arr[i-k]+arr[i];
////                if(sum<min){
////                    min=sum;
////                }
////            }
////        }
////        System.out.print(min);
//
////        String s= "aabbcdeeffg";
////        for(char a:s.toCharArray()){
////            1 appraoch use brute force to find
////                    othwise linkedhashmap
////        }
//
//        Deque<Integer> stack = new ArrayDeque<>();
////        push(7)
////        push(14)
////        pop()
////        push(21)
////        push(28)
////        pop()
////        push(35)
////        peek()
////        pop()
////        peek()
////
////        Final stack:21 7
////        Final top:21
////        Size:2
////        Removed values:14 28 35
////
////        Mystack s= new Mystack(5);
////        s.push(5);
////        s.push(10);
////        s.push(15);
////
////        System.out.println(s.pop());
////        System.out.println(s.peek());
////
////        s.push(20);
////
////        System.out.println(s.peek());
//
////        6=0110
////                10=1010;    6^10=1100
//
////        11
////        int[] arr={6, 3, 8, 3, 6, 8, 10};
////        int result=0;
////        for(int i:arr){
////            result^=i;
////        }
////        System.out.print(result);
//
////        result ^= arr[i]; because it is coombining both and then giving one answer not give fual answer
//
////        String s="I love java";
////        String[]arr=s.split(" ");
//////        System.out.print(Arrays.toString(arr));
////        for(int i=arr.length-1;i>=0;i--){
////            System.out.print(arr[i]+" ");
////        }
//
//        int[] arr = {5, 1, 3, 5, 2, 1, 4, 3};
//        int max_length = 0;
//        for (int i = 0; i < arr.length; i++) {
//            for (int j = i; j < arr.length; j++) {
//                boolean duplicate = false;
//
//
//                for (int k = i; k <= j; k++) {
//                    for (int l = k + 1; l <= j; l++) {
//
//                        if (arr[k] == arr[l]) {
//                            duplicate = true;
//                            break;
//                        }
//                    }
//                }
//
//
//                if (!duplicate) {
//                    int len = j - i + 1;
//
//                    if (len > max_length) {
//                        max_length = len;
//                }
//            }
//
//
//        }
//    }
//        System.out.print(max_length);
//
//    }}
//
