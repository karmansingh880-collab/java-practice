//package poki;
//
//import java.util.*;
//
//
//public class day_4_rev {
//    public static void main(String[] args){
////        int[] nums={2,-5,-2,-4,3};
////        int res = Integer.MIN_VALUE;
////        for (int n : nums) {
////            res = Math.max(res, n);
////        }
////
////        int curMax = 1, curMin = 1;
////
////        for (int n : nums) {
////            int temp = curMax * n;
////            curMax = Math.max(temp, Math.max(curMin * n, n));
////            curMin = Math.min(temp, Math.min(curMin * n, n));
////
////            res = Math.max(res, curMax);
////        }
////
////
////        System.out.print(res);
////        String s1="rat";
////        String s2="car";
////
////        char[] arr1=s1.toCharArray();
////        char[] arr2=s2.toCharArray();
////
////        Arrays.sort(arr1);
////        Arrays.sort(arr2);
////
////        String result1="";
////        for(char j:arr1){
////            result1+=j;
////        }
////        System.out.println(result1);
////
////        String result2="";
////        for(char j:arr2){
////            result2+=j;
////        }
////        System.out.println(result2);
////
////        if(result1.equals(result2)){
////
////        }
////String s1="0p";
////        String s = s1.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();        String s2 = s.replaceAll("\\s+\\d+", "").toLowerCase();
////        System.out.println(s2);
////        char[] arr=s2.toCharArray();
////        String res="";
////        for(int i=arr.length-1;i>=0;i--){
////            res+=arr[i];
////        }
////        System.out.println(res);
////        if(res.equals(s2)){
////            System.out.println("yes");
////        }
////        else{
////            System.out.println("no");
////        }
//String s1="add";
//String s2="egg";
//
//for(int i=0;i<s1.length();i++){
//    char c1 = s1.charAt(i);
//    char c2 = s2.charAt(i);
//
//    for(int j=0;j<s1.length();j++){
//        if(s1.charAt(j)==c1 && s2.charAt(j)!=c2){
//            System.out.print("false");
//        }
//        if(s1.charAt(j)!=c1 && s2.charAt(j)==c2){
//            System.out.print("false");
//        }
//    }
//}
//System.out.print("True");
//
//System.out.print(Arrays.toString(dailyTemperatures(new int[]{73, 74, 75, 71, 69, 72, 76, 73})));
//    }
////    class Solution {
////        public boolean isAnagram(String s, String t) {
////            char[] str1=s.toCharArray();
////            char[] str2=t.toCharArray();
////            Arrays.sort(str1);
////            Arrays.sort(str2);
////            return Arrays.equals(str1,str2);
////        }
////    }
////class Solution {
////    public int firstUniqChar(String s) {
////
////        char[] arr = s.toCharArray();
////
////        int left = 0;
////        int right = 0;
////
////        while (left < arr.length) {
////
////            if (right == arr.length) {
////                return left;
////            }
////
////            if (left != right && arr[left] == arr[right]) {
////                left++;
////                right = 0;
////            }
////            else {
////                right++;
////            }
////        }
////
////        return -1;
////    }
////}
////static int[] dailyTemperatures(int[] arr) {
////    int[] new_arr=new int[arr.length];
////    Deque <Integer> stack=new ArrayDeque<>();
////    for(int i=0;i<arr.length;i++){
////        while (!stack.isEmpty() && arr[stack.peek()] < arr[i]) {                if(arr[stack.peek()]<arr[i]){
////            int t=stack.pop();
////            new_arr[t] = i - t;                }
////        }
////        stack.push(i);
////    }
////    return new_arr;
////}
//}
