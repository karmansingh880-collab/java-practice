package poki;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class hash10 {
//    public static int removeElement(int[] arr, int var){
//        int insert=0;
//        for(int i=0;i<arr.length;i++){
//            if(arr[i]!=var){
//                arr[insert]=arr[i];
//                insert++;
//            }
//        }
//        return insert;
//    }
//
//    public static void main(String[] args){
//        int[] arr={22,33,22,33};
//        int var=22;
//        System.out.print(removeElement(arr,var));
//    }
//}


    public static void main(String[] args) {
//        int[] arr = {11, 22, 22, 44, 55, 55};
//
//        int insert = 0;
//        int[] new_arr=new int[arr.length];
//        for (int i = 0; i < arr.length; i++) {
//            boolean dup = false;
//            for (int j = 0; j < i; j++) {
//                if (arr[i] == arr[j]) {
//
//                    dup = true;
//                    break;
//                }
//            }
//
//            if (!dup) {
//                new_arr[insert] = arr[i];
//                insert++;
//
//            }
//        }
//        System.out.print(Arrays.toString(new_arr));

//        int[] arr={1,2,0,3};
//
//        for(int i=0;i<arr.length;i++){
//            int left_sum=0;
//            int right_sum=0;
//            for(int j=0;j<i;j++){
//                left_sum+=arr[j];
//            }
//            for(int k=i+1;k<arr.length;k++){
//                right_sum+=arr[k];
//            }
//            if(left_sum==right_sum){
//                System.out.println("Equilibrium Index = " + i);
//                return;
//        }
        int[] arr={1,2,3,3,1,3};
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num:arr){
            if(map.containsKey(num)){
                map.put(num,map.get(num)+1);
            }
            else {
                map.put(num,1);
            }
//            if(map.get(num)>1){
//                    System.out.println("Firdt duplicate: "+num);
//                    break;
                }

        int max_frq=0;
        int answer=-1;
        for(int key:map.keySet()){
            if(map.get(key)>max_frq){
                max_frq=map.get(key);
                answer=key;
            }
        }
        System.out.println(answer+":"+max_frq);

        }

    }
    // bug
//int second = arr[0];
//
//for(int i=0;i<arr.length;i++){
//        if(arr[i] > second){
//second = arr[i];
//        }
//        }
//
//        System.out.println(second);






