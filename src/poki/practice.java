package poki;
import java.util.*;

public class practice {
    public static void main(String[] args){
//        int[] arr={4, 2, 7, 4, 9, 2, 4};
//        HashMap<Integer,Integer> map=new HashMap<>();
//        for(int a:arr){
//            if(map.containsKey(a)){
//                map.put(a,map.get(a)+1);
//            }
//            else{
//                map.put(a,1);
//            }
//        }
//        int answer=-1;
//        int max_frq=0;
//        for(int i:map.keySet()){
//            if(map.get(i)>max_frq){
//                max_frq=map.get(i);
//                answer=i;
//            }
//        }
//        System.out.print(answer+":"+max_frq);
//        int[] arr={1, 2, 3, 4, 6, 8, 10};
//        int left=0;
//        int right=arr.length-1;
//        while(left<arr.length){
//            if(arr[left]+arr[right]==10){
//                System.out.println(arr[left]+":"+arr[right]);
//                left++;
//            }
//            else if(right==left){
//                right=arr.length-1;
//                left++;
//            }
//            else{
//                right--;
//            }
//
//        }
//        String s="swiss";
//        LinkedHashMap<Character,Integer> map=new LinkedHashMap<>();
//        for(char a:s.toCharArray()){
//            if(map.containsKey(a)){
//                map.put(a,map.get(a)+1);
//            }
//            else{
//                map.put(a,1);
//            }
//        }
//        char answer=' ';
//        int max_frq=0;
//        for(char i:map.keySet()){
//            if(map.get(i)==1){
//                max_frq=map.get(i);
//                answer=i;
//                System.out.print(answer+":"+max_frq);
//                break;
//            }
//        }

//        int x = 12 ^ 5 ^ 7 ^ 12 ^ 5;
//        System.out.println(x);
//        because it converts all in 4 2 1 rule and if 1 or 0 are same 2 number then it will be 0 other wise 1;

int [] arr={3, 8, 2, 5, 7, 1, 10, 6};
        int left=0;
        int right=arr.length-1;
        while(left<arr.length){
            if(arr[left]-arr[right]==9){
                System.out.println(arr[left]+":"+arr[right]);
                left++;
            }
            else if(right==0){
                right=arr.length-1;
                left++;
            }
            else{
                right--;
            }

        }

    }

}
