//package poki;
//import java.util.*;
//
//
//public class str4 {
//    public static void main(String[] args){
////        int [] arr={2,7,8,3,8};
////        int target=9;
////        int sum=0;
////        int answer=-1;
////        int max=Integer.MIN_VALUE;
////        HashMap<Integer,Integer> map=new HashMap<>();
////        for(int k:arr){
////            if(map.containsKey(k)){
////                map.put(k,map.get(k)+1);
////            }
////            else{
////                map.put(k,1);
////            }
////        }
////        for(int k:map.keySet()){
//////             sum=target-k;
//////             if(map.containsKey(sum)){
//////                 System.out.print(" values are : " + sum+ " and " + k);
//////                 break;
//////
//////             }
//////             else{
//////                 System.out.print("none");
////            if(map.get(k)>max){
////                max=map.get(k);
////                answer=k;
////             }
////
////
////        }
////        System.out.print(answer+" : "+ max);
//
//
//        String name="silent";
//        String name2="listen";
//
//        HashMap<Character,Integer> map=new HashMap<>();
//        char[] arr= name.toCharArray();
//        char[] arr1=name2.toCharArray();
//
//        for(char i:arr){
//            if(map.containsKey(i)){
//                map.put(i,map.get(i)+1);
//            }
//            else{
//                map.put(i,1);
//            }
//        }
//        for(char i:arr1){
//                if (!map.containsKey(i)) {
//                    System.out.println("Not Anagram");
//                    return;
//
//            }
//            else{
//                    map.put(i,map.get(i)-1);
//            }
//        }
//            for (Map.Entry<Character, Integer> entry : map.entrySet()) {
//
//                if (entry.getValue() != 0) {
//                    System.out.println("Not Anagram");
//                    return;
//                }
//            }
//
//            System.out.println("Anagram");
//        }
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//    }
//
//}
