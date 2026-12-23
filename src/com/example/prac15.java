package com.example;



//class Solution{
//    public int val(int[] arr){
//        int max=0;
//        int sec_max=0;
//        for(int i=0;i<arr.length;i++){
//            if (arr[max]<arr[i]){
//                sec_max=max;
//                max=i;
//            }
//            else if(arr[sec_max]<i && (arr[sec_max]!=arr[max])){
//                arr[sec_max]=i;
//            }
//        }return arr[sec_max];
//    }
//}
//
//
//
//
//public class prac15 {
//    public static void main(String[] args){
//        Solution s=new Solution();
//
//        System.out.print(s.val(new int[]{1, 2, 3, 4, 5}));
//
//}
////}
//
//class Solution {
//
//    public int val(int[] arr, int k) {
//
//        // Step 1: Calculate first window
//        int sum = 0;
//
//        for(int i = 0; i < k; i++) {
//            sum += arr[i];
//        }
//
//        // Step 2: First window is also the first maximum
//        int max_sum = sum;
//
//        // Step 3: Slide the window
//        for(int i = 0; i < arr.length - k; i++) {
//
//            sum = sum - arr[i] + arr[i + k];
//
//            if(sum > max_sum) {
//                max_sum = sum;
//            }
//        }
//
//        return max_sum;
//    }
//}public class prac15 {
//    public static void main(String[] args){
//        Solution s=new Solution();
//
//        System.out.print(s.val(new int[]{2,1,5,1,3,2},3));
//
//}
//}

//class Solution{
//    public int val(int[] arr){
//        int min_price=arr[0];
//        int max_profit=0;
//        for(int i=0;i<arr.length;i++){
//            if (arr[i]<=min_price){
//                min_price=arr[i];
//
//            }
//            int profit=arr[i]-min_price;
//            if(max_profit<profit){
//                max_profit=profit;
//            }
//        }return max_profit;
//    }
//}


//public class prac15 {
//    public static void main(String[] args){
//        Solution s=new Solution();
//
//        System.out.print(s.val(new int[]{7,1,5,3,6,4}));
//    }}


//class Solution{
//    public int val(int[] arr){
//        int max_num=arr[0];
//        int sum=0;
//        for(int i=0;i<arr.length;i++){
//            sum+=arr[i];
//            if (sum<0){
//                sum=0;
//            }
//            if (sum>max_num){
//                max_num=sum;
//            }
//        }
//        return max_num;
//    }
//}
//
//public class prac15 {
//    public static void main(String[] args){
//        Solution s=new Solution();
//
//        System.out.print(s.val(new int[]{-2,1,-3,4,-1,2,1,-5,4}));
//    }}


//class Solution{
//    public int val(int[] arr, int l, int r){
//        int[] prefix=new int[arr.length];
//        int sum=0;
//
//        for(int i=0;i<arr.length;i++){
//            sum+=arr[i];
//            prefix[i]=sum;
//        }
//        if (l<=0){
//            return prefix[r];
//        }
//        else{
//            return prefix[r]-prefix[l-1];
//        }
//    }
//}
//
//public class prac15 {
//    public static void main(String[] args){
//        Solution s=new Solution();
//
//        System.out.print(s.val(new int[]{2,4,1,6,3,8},2,5));
//    }}


//class Solution{
//    public int val(int[] arr,int k){
//        int sum=0;
//
//        for(int i=0;i<k;i++){
//            sum+=arr[i];
//        }
//        int max_sum=sum;
//
//            for(int j=0;j< arr.length-k;j++){
//                sum=sum-arr[j]+arr[k+j];
//                if(sum > max_sum) {
//                    max_sum = sum;
//                }
//            }
//        return max_sum;
//        }
//
//    }



class Solution {

    public void val(int[] arr) {

        for(int i = 0; i < arr.length; i++) {

            boolean dup = false;

            // Check if current element appeared before
            for(int j = 0; j < i; j++) {

                if(arr[i] == arr[j]) {
                    dup = true;
                    break;
                }
            }

            // Print only if not duplicate
            if(!dup) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}

public class prac15 {
    public static void main(String[] args) {

        Solution s = new Solution();

        s.val(new int[]{2,4,2,4,3,3});
    }
}