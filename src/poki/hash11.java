package poki;

import java.util.HashMap;
import java.lang.*;



public class hash11 {
//
//    public static void insert(int[] arr,int size, int val,  int index){
//
//    }

    public static void main(String[] args) {
//        int[] arr={1,2,3,4,5};
//        int index=2;
//        int value=25;
//        int n=arr.length;
//        for(int i = n-1; i > index; i--){
//            arr[i] = arr[i-1];
//        }
//        arr[index] = value;
//        int mx=Integer.MIN_VALUE;
//        int[] arr={1,2,3,4,5,7};
//        for(int i=0;i<arr.length;i++){
//            for(int j=i;j<arr.length;j++){
//                int sum=0;
//                for(int k=i;k<=j;k++){
//                     sum+=arr[k];
//                    System.out.print(arr[k]+" ");
//                    if (mx<sum){
//                        mx=sum;
//                    }
//                }
//                System.out.println();
//
//            }
//        }
//        System.out.print("max sum is "+ mx);
        HashMap<Character, Integer> map = new HashMap<>();
        String name = "silent";
        String name1 = "listen";
        char[] arr = name.toCharArray();
        char[] arr1 = name1.toCharArray();
        for (char x : arr) {
            if (map.containsKey(x)) {
                map.put(x, map.get(x) + 1);
            } else {
                map.put(x, 1);
            }


        }
        for (char x1 : arr1) {
            if (map.containsKey(x1)) {
                map.put(x1, map.get(x1) - 1);
            }


            }
        for (var pair : map.entrySet()) {
            if (pair.getValue() != 0) {
                System.out.print("false");
            } else {
                System.out.print("True");
            }
        }
    }
}
