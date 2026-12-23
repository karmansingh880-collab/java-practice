package poki;
import java.util.*;

class Mystack{
    int [] arr;
    int top;
            Mystack(int size){
        arr=new int [size];
        top=-1;
            }
            void push(int value){
                top++;
    arr[top]=value;
              }
              int pop(){
            return arr[top--];
            }
            int getmin(){
                int min=arr[0];
                for(int i=0;i<arr.length;i++){
                    if(arr[i]<min){
                        min=arr[i];
                    }
                }
                return min;

            }
}


public class str_stack4{
    public static void main(String[] args){
//        int[] nums = {4, 1, 4, 2, 1, 7, 2, 9};
//        HashSet<Integer> map=new HashSet<>();
//        for(int arr:nums){
//            if (map.contains(arr)){
//                map.remove(arr);
//            }
//            else{
//                map.add(arr);
//            }
//        }
//        System.out.print(map.iterator().next());

//        String s="programming";
//
//        HashMap<Character, Integer> map = new HashMap<>();
//
//        for (char num : s.toCharArray()) {
//            map.put((char) num, map.getOrDefault((char)num, 0) + 1);
//        }
//
//        for (char num : map.keySet()) {
//            if (map.get(num) == 2) {
//                System.out.println(num);
//                break;
//            }
//        }
//
//        Mystack s=new Mystack(3);
//        s.push(10);
//        s.push(20);
//        s.push(30);
//        System.out.print(s.getmin());

//        class Solution {
//            public int maxProfit(int[] prices) {
//                int min=prices[0];
//                int max_profit=0;
//                for(int i=0;i<prices.length;i++){
//                    if(prices[i]<min){
//                        min=prices[i];
//                    }
//                    int profit=prices[i]-min;
//                    if(max_profit<profit){
//                        max_profit=profit;
//                    }
//                }
//                return max_profit;
//            }
//        }
//        int [] arr={2, 3, 1, 2, 4, 3};
//        int min_length=Integer.MAX_VALUE;
//        for(int i=0;i<arr.length;i++){
//            for(int j=i;j<arr.length;j++){
//                int sum=0;
//
//                    for(int k=i;k<=j;k++){
//                        sum+=arr[k];
//                    }
//
//                    if (sum>=7){
//
//                        int len=j-i+1;
//                        if(min_length>len){
//                            min_length=len;
//                        }
//                    }
//                }
//
//        }
//        System.out.print(min_length);

//        String s="abcabcbb";
//        int max_length=0;
//        char[] arr=s.toCharArray();
//        for(int i=0;i<arr.length;i++){
//            for(int j=0;j<arr.length;j++){
//                boolean duplicate = false;
//                for(int k=i;k<=j;k++){
//                    for(int o=k+1;o<=j;o++) {
//
//                        if (arr[k] == arr[o]) {
//                            duplicate = true;
//
//                            break;
//                        }
//                    }
//                    if(duplicate){
//                        break;
//                    }
//                }if(!duplicate) {
//                        int len = j - i + 1;
//                        if (max_length < len) {
//                            max_length = len;
//                        }
//                    }
//
//                }
//
//            }
//        System.out.print(max_length);// take little help here jsut put this again after 3-4 days
        int [] arr={4, 1, 2, 1, 2, 4, 7};
            int result=0;
            for(int i=0;i<arr.length;i++){
                result^=arr[i];
            }
            System.out.print(result);

    }
}
