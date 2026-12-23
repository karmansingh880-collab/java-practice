package poki;

import java.util.*;

public class day3 {
    public static void main(String[] args) {

//
//        int[] arr={0,1,0,1};
//
//
//        int max_count=0;
//
//
//        for(int i=0;i<arr.length;i++){
//            int balance=0;
//
//            for(int j=i;j<arr.length;j++){
//
//                if (arr[j] == 0) {
//                    balance--;
//                } else {
//                    balance++;
//                }
//
//                 balance += arr[j] == 0 ? -1 : 1;
//
//                if (balance == 0) {
//                    max_count = Math.max(max_count, j - i + 1);
//                }
//            }
//
//        }
//        System.out.print(max_count);


//        System.out.print(subarraySum(arr,7));
////        int[] arr = {3, -2, 5, 1, -4};
////        int sum=0;
////        int[] new_arr=new int[arr.length];
////        for(int i=0;i<arr.length;i++){
////            sum+=arr[i];
////            new_arr[i]=sum;
////        }
////        System.out.print(Arrays.toString(new_arr));
////
////        int l=1;
////        int r=3;
////
////        if (l==0) {
////            System.out.print(new_arr[r]);
////        }
////        else{
////            System.out.print(new_arr[r]-new_arr[l-1]);
////        }
//
//        int[] weights = {3, 2, 2, 4, 1, 4};
//        int l = 0;
//        int sum = 0;
//        for (int i : weights) {
//            l = Math.max(l, i);
//            sum += i;
//        }
//        int r = sum;
////        System.out.print(l);
////        System.out.print(sum);
//
//        int days = 3;
//
//
//        while (l < r) {
//
//            int m = l + (r - l) / 2;
//            int d = 1;
//            int c = 0;
//            for (int j : weights) {
//                c += j;
//                if (c > m) {
//
//                    d += 1;
//                    c = j;
//                }
//            }
//            if (d > days) {
//                l = m + 1;
//            } else {
//                r = m;
//            }
//        }
//        System.out.print(l);
//
//        int[] arr={2, 3, 1};
//        int k=3;
//        System.out.print(subarraySum(arr,k));

    }
//    static int subarraySum(int[] arr, int k) {
//        int count = 0;
//
//        for (int i = 0; i < arr.length; i++) {
//            int sum = 0;
//            for (int j = i; j < arr.length; j++) {
//                sum += arr[j];
//                if (sum % k==0) {
//                    count++;
//                }
//            }
//        }
//
//        return count;
//    }
//static int subarraySum(int[] arr, int k) {
//    Map<Integer, Integer> freq = new HashMap<>();
//    freq.put(0, 1);  // Prefix before the array starts
//
//    int prefix = 0;
//    int count = 0;
//
//    for (int value : arr) {
//        prefix += value;
//        count += freq.getOrDefault(prefix - k, 0);
//        freq.put(prefix, freq.getOrDefault(prefix, 0) + 1);
//    }
//
//    return count;
//}
//static int[] twoSum(int[] nums, int target) {
//    HashMap<Integer, Integer> map = new HashMap<>();
//
//    for (int i = 0; i < nums.length; i++) {
//        int needed = target - nums[i];
//
//        if (map.containsKey(needed)) {
//            return new int[]{map.get(needed), i};
//        }
//
//        map.put(nums[i], i);
//    }
//
//    return new int[]{-1, -1};
//}
//    static int subarraySum(int[] nums, int k) {
//            HashMap<Integer, Integer> freq = new HashMap<>();
//            freq.put(0, 1); // Running sum before the first element
//
//            int prefix = 0;
//            int count = 0;
//
//            for (int value : nums) {
//                prefix += value;
//                int needed = prefix - k;
//                count += freq.getOrDefault(needed, 0);
//                freq.put(prefix, freq.getOrDefault(prefix, 0) + 1);
//            }
//
//            return count;
//        }
//static int subarraySum(int[] nums, int k) {
//    HashMap<Integer, Integer> freq = new HashMap<>();
//    freq.put(0, 1);
//
//    int prefix = 0;
//    int count = 0;
//
//    for (int value : nums) {
//        prefix += value;
//        int remainder = Math.floorMod(prefix, k);
//        count += freq.getOrDefault(remainder, 0);
//        freq.put(remainder, freq.getOrDefault(prefix, 0) + 1);
//    }
//
//    return count;
//}


}
