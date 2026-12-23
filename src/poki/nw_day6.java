package poki;
import java.util.*;
import java.util.ArrayDeque;
import java.util.Deque;

//class Mystack{
//
//    Deque<Integer> stack=new ArrayDeque<>();
//    Deque<Integer> minstack=new ArrayDeque<>();
//
//    void push(int value){
//        stack.push(value);
//        if(minstack.isEmpty()){
//            minstack.push(value);
//        }
//        else if(value<=minstack.peek()){
//            minstack.push(value);
//        }
//    }
//    void pop(){
//        int value=stack.pop();
//        if(value==minstack.peek()){
//            minstack.pop();
//        }
//    }
//
//    int top(){
//        int top=stack.peek();
//        return top;
//    }
//    int getmin(){
//        return minstack.peek();
//    }
//}
//
public class nw_day6 {
    public static void main(String[] args) {
//        String s = "abba";
//        char[] arr = s.toCharArray();
//        HashMap<Character, Integer> map = new HashMap<>();
//        int max_length = Integer.MIN_VALUE;
//        int left = 0;
//        int right = 0;
//
//        if(s.isEmpty()){
//
//        }
//        while (left < arr.length) {
//            if (right == arr.length) {
//                break;
//            }
//            if (left != right) {
//                if (map.containsKey(arr[right])) {
//                    int len = right - left;
//                    map.remove(arr[left]);
//                    left++;
//                    if (len > max_length) {
//                        max_length = len;
//                    }
//
//
//                } else {
//                    int len = right - left+1;
//                    if (len > max_length) {
//                        max_length = len;
//                    }
//                    map.put(arr[right], right);
//                    right++;
//                }
//
//            }  else {
//                map.put(arr[right], right);
//                right++;
//            }
//        }
//        if (arr.length == 1) {
//            System.out.print(1);
//        } else {
//            System.out.print(max_length);
//        }

        int [] arr={0,1,1,1,0,1,1,0,1};
        int count=0;
        int max_count=Integer.MIN_VALUE;
        int left=0;
        int right=0;
        while(left<arr.length){
            if(right==arr.length){
                break;
            }
            if(arr[left]==0 && arr[right]==0){
                left++;
                right++;
            }
            else if(arr[left]==1& arr[right]==1){
                count++;
                right++;

            }
            else if(arr[left]==1 && arr[right]==0){
                if(max_count<count){
                    max_count=count;
                }
                int top=right+1;
                if(top>=arr.length){
                    break;
                }else {
                    while (arr[top] != 0) {

                        count++;
                        if (max_count < count) {
                            max_count = count;
                        }
                        right++;
                    }
                }
                if(arr[right+1]==0){
                    left=right;
                    count=0;
                }
            }
        }
        System.out.print(max_count);
    }

}

//public int longestUnique(String s) {
//    char[] arr = s.toCharArray();
//    HashMap<Character,Integer> map=new HashMap<>();
//    int max_length=Integer.MIN_VALUE;
//    int left=0;
//    int right =0;
//    while(left<arr.length){
//        if(left!=right){
//            if(map.containsKey(right)){
//                int len=right-left;
//                map.remove(arr[right]);
//                left++;
//                if(len>max_length){
//                    max_length=len;
//                }
//
//            }
//            else {
//                map.put(arr[right],map.get(right));
//                right++;
//            }
//        }
//        else{
//            right++;
//        }
//    }
//    return map;
//
//}
