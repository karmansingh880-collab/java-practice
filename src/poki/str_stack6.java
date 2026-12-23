//package poki;
//
//import java.util.*;
//import java.util.*;
//
//class Solution {
//    public int[] dailyTemperatures(int[] arr) {
//
//        int[] answer = new int[arr.length];
//        Deque<Integer> stack = new ArrayDeque<>();
//
//        for (int i = 0; i < arr.length; i++) {
//
//            while (!stack.isEmpty() && arr[i] > arr[stack.peek()]) {
//
//                int prev = stack.pop();
//
//                answer[prev] = i - prev;
//            }
//
//            stack.push(i);
//        }
//
//        return answer;
//    }
//}
//class Solution {
//    public boolean isValid(String s) {
//        Deque<Character> stack = new ArrayDeque<>();
//
//        for (char i : s.toCharArray()) {
//
//            if (i == '(' || i == '{' || i == '[') {
//                stack.push(i);
//            }
//            else {
//
//                if (stack.isEmpty()) {
//                    return false;
//                }
//
//                char top = stack.peek();
//
//                if ((top == '{' && i == '}') ||
//                        (top == '(' && i == ')') ||
//                        (top == '[' && i == ']')) {
//
//                    stack.pop();
//                }
//                else {
//                    return false;
//                }
//            }
//        }
//        class Solution {
//            public int[] productExceptSelf(int[] arr) {
//                int left=0;
//                int right=0;
//                int [] new_arr=new int [arr.length];
//                int mul=1;
//                while(left<arr.length){
//
//                    if(right==arr.length){
//                        new_arr[left]=mul;
//                        mul=1;
//                        left++;
//                        right=0;
//                    }
//                    else if(left!=right){
//                        mul*=arr[right];
//                        right++;
//                    }
//                    else if(left==right){
//                        right++;
//                    }
//
//                }
//                return new_arr;
//
//            }
//        }
//
//        if (!stack.isEmpty()) {
//            return false;
//        }
//
//        return true;
//    }
//}
//
//public class str_stack6 {
//    public static void main(String[] args){
////        int[] arr={73,74,75,71,69,72,76,73};
//        Deque<Integer> stack=new ArrayDeque<>();
////
////        int left=0;
////        int right=1;
////        while(left<arr.length){
////            if(right==arr.length){
////                left++;
////                right=left+1;
////            }
////            else if(arr[left]<arr[right]){
////
////                int diff=right-left;
////                answer[left]=diff;
////                stack.push(right);
////            left++;
////            right=left+1;
////            }
////            else if(arr[left]>arr[right]){
////                stack.pop();
////                right++;
////            }
////        }
////        System.out.print(Arrays.toString(answer));
//
//
////        int[] arr={4,5,2,10,8};
////        int [] answer=new int[arr.length];
////
////        for(int i=0;i<arr.length;i++){
////            answer[i]=-1;
////            while(!stack.isEmpty() && arr[i]>arr[stack.peek()]){
////                int prev=stack.pop();
////                answer[prev]=i-prev;
////            }
////            stack.push(i);
////        }
////        System.out.print(Arrays.toString(answer));
////        System.out.print(stack);
//
////        String s="pwwkew";
////        char[] arr=s.toCharArray();
////        int max_length=Integer.MIN_VALUE;
////
////        for(int i=0;i<arr.length;i++){
////            for(int j=i;j<arr.length;j++){
////                boolean check=false;
////                for(int k = i; k < j; k++) {
////                    for(int l = k + 1; l <= j; l++) {
////
////                        if(arr[k] == arr[l]) {
////                            check = true;
////                            break;
////                        }
////                    }
////
////                    if(check) {
////                        break;
////                    }
////                }
////
////                if(!check){
////                    int len=j-i+1;
////                    if(max_length<len){
////                        max_length=len;
////                    }
////
////                }
////                }
////            }
////
////        System.out.print(max_length);
//
////        String s="eceab";
////        char[] arr=s.toCharArray();
////        int max_length=Integer.MIN_VALUE;
////        int left=0;
////        int right=1;
////        while(right<arr.length){
////            for(int i=left;i<right;i++){
////                HashMap<Character,Integer> map=new HashMap<>();
////                for(char k:arr){
////                    if(map.containsKey(k)){
////                        map.put(k,map.get(k)+1);
////                    }
////                    else{
////                        map.put(k,1);
////                    }
////                }
////
////                for(char check:map.keySet()){
////                    if(map.get(check)<=2){
////
////                    }
////                }
////
////            }
////
////        }
//        int[] arr={4, 1, 2, 1, 2};
//        int result=0;
//        for(int i=0;i<arr.length;i++){
//            result^=arr[i];
//        }
//        System.out.print(result);
//
//    }
//}
