package poki;
import java.util.*;
//class Solution {
//    public double findMaxAverage(int[] nums, int k) {
//
//        double max_avg = -Double.MAX_VALUE;
//        double sum = 0;
//        double avg = Double.MIN_VALUE;
//        if(nums.length==1){
//            max_avg=nums[0];
//
//        }
//        else{
//            for (int i = 0; i < nums.length; i++) {
//                if (i < k) {
//                    sum += nums[i];
//                } else {
//                    sum = sum - nums[i - k] + nums[i];
//                }
//                if (i >= k - 1) {
//                    avg = sum / k;
//
//                    if (max_avg < avg) {
//                        max_avg = avg;
//                    }
//                }
//
//
//            }
//        }
//        return max_avg;
//    }
//}
//class Solution {
//    public int minSubArrayLen(int target, int[] nums) {
//        int min_len = Integer.MAX_VALUE;
//        int sum = 0;
//        int left = 0;
//
//        for (int right = 0; right < nums.length; right++) {
//
//            sum += nums[right];
//
//            while (sum >= target) {
//
//                int len = right - left + 1;
//
//                if (min_len > len) {
//                    min_len = len;
//                }
//
//                sum -= nums[left];
//                left++;
//            }
//        }
//
//        if(min_len!=Integer.MAX_VALUE) {
//            return min_len;
//        }
//        return 0;
//    }
//}
//take help

public class nw_day4 {
    public static void main(String[] args) {
//        int[] nums = {1,2,3,4,5};
//        int min_len = Integer.MAX_VALUE;
//        int len = 0;
//        int sum=0;
//        int left=0;
//
//        for(int right=0;right < nums.length;right++){
//
//
//            sum+=nums[right];
//
//            while(sum>=11){
//                len=right-left+1;
//                if(min_len>len){
//                    min_len=len;
//                }
//                sum-=nums[left];
//                left++;
//            }
//
//
//
//
//        }
//        System.out.print(min_len);

int[] arr={4, 1, 2, 1, 2};
int reuslt=0;
for(int i=0;i<arr.length;i++){
    reuslt^=arr[i];
}
System.out.print(reuslt);







    }
}


