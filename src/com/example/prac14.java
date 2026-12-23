//package com.example;
//import java.util.Arrays;
//
//class solution{
////    public static void main(String[] args){
//    private int[] prefix() {
//        int[] arr = {1, 3, 5, 6, 7};
//        int prefix = 0;
//        int[] new_arr = new int[arr.length];
//        int insert = 0;
////        new_arr[insert]=arr[0];
//        for (int i = 0; i < arr.length; i++) {
//            prefix = arr[i] + prefix;
//            new_arr[insert] = prefix;
//            insert++;
//        }
//        return new_arr;
//    }
//    public int val(int left, int right){
//
//        int answer=0;
//        int[] prefix = prefix();
//
//        if(left==0){
//            answer=prefix()[right];
//            return answer;
//            }
//        else{
//                answer=prefix[right]-prefix[left-1];
//            return answer;
//            }
//
////        System.out.print(prefix(1,3));
//
//
//
//    }
//}


class Solution{
    public int subarr(int[] arr){
        int max=0;
        int sum=0;
        for(int i=0;i<arr.length-1;i++){
            if (arr.length==1){
                sum=arr[arr.length-1];
            }
            else    sum+=arr[i];
                if (sum>max){
                    max=sum;
                }
                if(sum<0){
                    sum=0;
                }
            }

        return max;
    }
}
public class prac14 {
    public static void main(String[] args) {
        Solution k = new Solution();
        int answer = k.subarr(
                new int[]{1}
        );
        System.out.println(answer);
    }
}
//
//1. Sliding Window
//Use: take  a k value in which that much will be plus at that point and find the maximum result
//Formula:sum+arr[i]+arr[i-k]
//Time:o(n)
//        2. Buy & Sell Stock
//Variables:minimum buy and max profit
//Idea:check each elemt that if i buy this will i get profit or not so buy the minimum elment annd find the max profit
//Time:o(n)
//        3. Prefix Sum
//Build:first find sum of one after another and put in new arr and then simply use formula to find that prfix sum
//Query:if left==0
//arr[right]
//else
// arr[r]-ar[l]
//Time:o(1)
//        4. Kadane
//When sum becomes negative: then skip and make sum=0
//Maximum variable:2
//Time:o(n^2)

