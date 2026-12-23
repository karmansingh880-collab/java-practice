//package poki;
//import java.util.*;
//class Mystack {
//    int top;
//    int [] arr;
//
//    Mystack(int size){
//
//        arr=new int[size];
//        top=-1;
//    }
//    void push(int value){
//        arr[top]=value;
//        top++;
//    }
//    int pop(){
//        top--;
//        return arr[top];
//    }
//    int peek(){
//        return arr[top];
//    }
//
//    boolean isEmpty(){
//        return arr[top]==-1;
//    }
////    top reprsents the top element in stack
////    top-1 because array index start at 0
//    //underflwo for pop and overflow for push
//}
//class Solution {
//    public int firstUniqChar(String s) {
//        char[] arr=s.toCharArray();
//        int left=0;
//        int right=1;
//        while(left<arr.length){
//            if(right<arr.length){
//                return left;
//
//            }
//            else if(arr[left]==arr[right]){
//                left++;
//                right=left+1;
//            }
//            else if(left==arr.length-1){
//                return left;
//
//            }
//            else{
//                right++;
//            }
//        }
//        return -1;
//    }
//}
//
//
//
//
//public class str_stack3 {
//    public static void main(String[] args){
////        int [] arr={2,3,4,5,2,3,4};
////        int result=0;
////        for(int i=0;i<arr.length;i++){
////            result^=arr[i];
////        }
////        System.out.print(result);
//        String s="aabb";
//        char[] arr=s.toCharArray();
//        int left=0;
//        int right=1;
//        while(left<arr.length){
//            if(right==arr.length){
//                System.out.print(left);
//
//            }
//            else if(arr[left]==arr[right]){
//                if(arr[arr.length-2]== arr[arr.length-1]){
//                    System.out.print(-1);
//                }
//                left++;
//                right=left+1;
//            }
//            else if (left == arr.length) {
//                System.out.print(-1);
//            }
//            else{
//                right++;
//            }
//        }
//        class Solution {
//            public int firstUniqChar(String s) {
//
//                char[] arr = s.toCharArray();
//
//                int left = 0;
//                int right = 0;
//
//                while (left < arr.length) {
//
//                    if (right == arr.length) {
//                        return left;
//                    }
//
//                    if (left != right && arr[left] == arr[right]) {
//                        left++;
//                        right = 0;
//                    }
//                    else {
//                        right++;
//                    }
//                }
//
//                return -1;
//            }
////        } take help
//
//
//
//
//        // hashmap allow me to remmber key and value
//        // window is the size of k that generate by loop interation in main array
//        // in many cases inde value wil bee decreased
//        // left mainly moves when right is wither decrease at each iteration checking and when equal to left , left moves
//
//
//        class Solution {
//            public boolean isValid(String s) {
//                Deque<Character> stack = new ArrayDeque<>();
//
//                for (char i : s.toCharArray()) {
//
//                    if (i == '(' || i == '{' || i == '[') {
//                        stack.push(i);
//                    }
//                    else {
//
//                        if (stack.isEmpty()) {
//                            return false;
//                        }
//
//                        char top = stack.peek();
//
//                        if ((top == '{' && i == '}') ||
//                                (top == '(' && i == ')') ||
//                                (top == '[' && i == ']')) {
//
//                            stack.pop();
//                        }
//                        else {
//                            return false;
//                        }
//                    }
//                }
//
//                if (!stack.isEmpty()) {
//                    return false;
//                }
//
//                return true;
//            }// take help on this one
//        }
//
//    }
//
//        class Solution {
//            public int singleNumber(int[] nums) {
//                int result=0;
//                for(int i=0;i<nums.length;i++){
//                    result^=nums[i];
//                }
//                return result;
//            }
//        }
//
//
//    }
//
