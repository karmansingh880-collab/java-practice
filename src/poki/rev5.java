package poki;

import java.util.*;

public class rev5 {
    public static void main(String[] args){
//        int[] arr={73,74,75,71,69,72,76,73};
//        int [] new_arr=new int[arr.length];
//        Deque<Integer> stack=new ArrayDeque<>();
//        for (int i=0;i<arr.length;i++){
//            while(!stack.isEmpty() && arr[stack.peek()]<arr[i]){
//                int p=stack.pop();
//                new_arr[p]=i-p;
//            }
//            stack.push(i);
//        }
//        System.out.print(Arrays.toString(new_arr));
//        int[] nums={-2,1,-3,4,-1,2,1,-5,4};
//        int max_sum=Integer.MIN_VALUE;
//        int sum=0;
//        for(int i=0;i<nums.length;i++){
//            sum+=nums[i];
//            if(sum>max_sum){
//                max_sum=sum;
//            }
//            if(sum<0){
//                sum=0;
//            }
//        }
//        System.out.print(max_sum);

        String s = "dvdf";

        int max_count = 0;
        int left = 0;

        HashSet<Character> set = new HashSet<>();

        for (int right = 0; right < s.length(); right++) {

            char ch = s.charAt(right);

            while (set.contains(ch)) {
                set.remove(s.charAt(left));
                left++;
            }

            set.add(ch);

            max_count = Math.max(max_count, right - left + 1);
        }

        System.out.println(max_count);

    }
//    public boolean isIsomorphic(String s, String t) {
//        int map1[]=new int[200];
//        int map2[]=new int[200];
//
//        if(s.length()!=t.length())
//            return false;
//
//
//        for(int i=0;i<s.length();i++)
//        {
//            if(map1[s.charAt(i)]!=map2[t.charAt(i)])
//                return false;
//
//            map1[s.charAt(i)]=i+1;
//            map2[t.charAt(i)]=i+1;
//        }
//        return true;
//    }
//public int minSubArrayLen(int target, int[] nums) {
//    int min_len = Integer.MAX_VALUE;
//    int sum = 0;
//    int left = 0;
//
//    for (int right = 0; right < nums.length; right++) {
//
//        sum += nums[right];
//
//        while (sum >= target) {
//
//            int len = right - left + 1;
//
//            if (min_len > len) {
//                min_len = len;
//            }
//
//            sum -= nums[left];
//            left++;
//        }
//    }
//
//    if(min_len!=Integer.MAX_VALUE) {
//        return min_len;
//    }
//    return 0;
//}
}
