package poki;
import java.util.*;

public class practice1 {
    public static void main(String [] args){
//        int[] arr={4, 7, 4, 2, 9, 7, 2, 5};
//        LinkedHashMap<Integer,Integer> map=new LinkedHashMap<>();
//        for(int i:arr){
//            if (map.containsKey(i)){
//                map.put(i,map.get(i)+1);
//
//            }
//            else{
//                map.put(i,1);
//            }
//
//            }
//        for(int a:map.keySet()){
//            if(map.get(a)==2){
//                System.out.println(a);
//            }
//        }

//        String s="abcbdeaf";
//        char[] arr=s.toCharArray();
//        int max_length=0;
//        for(int i=0;i<arr.length;i++){
//            for(int j=i;j<arr.length;j++){
//                boolean len=false;
//
//                for(int k=i;k<j;k++){
//                    if(arr[k]==arr[j]){
//                         len=true;
//                         break;
//                    }
//                }
//                int wo = j - i + 1;
//                if(len){
//                    break;
//                }
//                else{
//                    if (wo > max_length) {
//                    max_length= wo;
//                }
//            }
//        }
//
//    }
//        System.out.print(max_length);


        int[] arr={5, 3, 8, 2, 7, 4};
        Deque <Integer> stack=new ArrayDeque<>();
        for(int i:arr){
            stack.push(i);
        }
        int[] new_arr=new int[arr.length];
        int left=0;
        int right=1;
        while(left<arr.length){
            new_arr[left]=-1;
            if(arr[right]==arr.length-1){
                break;
            }
            else if(arr[left]>arr[right]){
                new_arr[left]=arr[right];
                left++;
                right++;
            }

            else{
                left++;
                right++;
            }
        }
        System.out.print(Arrays.toString(new_arr));
}}
