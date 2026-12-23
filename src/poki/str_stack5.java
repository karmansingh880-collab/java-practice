package poki;
import java.util.*;

//class Solution {
//    public int[] twoSum(int[] nums, int target) {
//        int left=0;
//        int right=1;
//        while(left<nums.length){
//            if(right==nums.length){
//                break;
//            }
//            else if(nums[left]+nums[right]==target){
//                return new int []{left,right};
//            }
//            else if(right==nums.length-1){
//                left++;
//                right=left+1;
//            }
//            else{
//                right++;
//            }
//        }
//        return new int[]{-1};
//    }
//}
//class Solution {
//    public int maxProfit(int[] prices) {
//        int min=prices[0];
//        int max_profit=0;
//        for(int i=0;i<prices.length;i++){
//            if(prices[i]<min){
//                min=prices[i];
//            }
//            int profit=prices[i]-min;
//            if(max_profit<profit){
//                max_profit=profit;
//            }
//        }
//        return max_profit;
//    }
//}
public class str_stack5 {
    public static void main(String[] args) {
//        int[] arr={2, 3, 1, 2, 4, 3};
//        int min_len=Integer.MAX_VALUE;
//        for(int i=0;i<arr.length;i++){
//            for(int j=0;j<arr.length;j++){
//                int sum=0;
//                for(int k=i;k<=j;k++){
//                    sum+=arr[k];
//                }
//                if (sum>=7){
//                    int len=j-i+1;
//                    if(min_len>len){
//                        min_len=len;
//                    }
//                }
//            }
//        }
//        System.out.print(min_len);

//        int [] arr={4, 2, -3, 1, 6};
//        int len=0;
//        for(int i=0;i<arr.length;i++ ){
//            for(int j=i;j<arr.length;j++){
//                int sum=0;
//                for(int k=i;k<=j;k++){
//                    sum+=arr[k];
//                }
//
//                if (sum==0) {
//                    System.out.println("exits");
//                }
//                }
//            }
//
//        System.out.println("does not exists");

//        String s="{";
//
//        Deque<Character> stack=new ArrayDeque<>();
//        for(char ch:s.toCharArray()){
//            if (ch=='(' || ch=='{' || ch=='['){
//                stack.push(ch);
//            }
//            else{
//                if(stack.isEmpty()){
//                    System.out.print("not balanced");
//                }
//                char top=stack.peek();
//                if((top=='{' && ch=='}')||
//                        (top=='[' && ch==']') ||
//                        (top=='(' && ch==')')){
//                    stack.pop();
//
//                }
//            }
//        }
//        if(stack.isEmpty()){
//            System.out.print("balanced");
//        }
//        else{
//            System.out.print("not balanced");
//        }

//        int [] arr={4, 5, 2, 10, 8};
//        int[] new_arr=new int[arr.length];
//        int left=0;
//        int right=1;
//        while(left<arr.length){
//            new_arr[left]=-1;
//            if(right==arr.length){
//                break;
//            }
//            else if(arr[left]<arr[right]){
//                new_arr[left]=arr[right];
//                left++;
//                right++;
//            }
//            else{
//                left++;
//                right++;
//            }
//        }
//        System.out.print(Arrays.toString(new_arr));

//        String s="abcabcabc";
//
//        int max_len=Integer.MIN_VALUE;
//        char[] arr=s.toCharArray();
//        for(int i=0;i<arr.length;i++){
//            for(int j=i;j<arr.length;j++){
//                HashMap<Character,Integer> map=new HashMap<>();
//
//                boolean ch=true;
//                for(int k=i;k<=j;k++){
//                    if(map.containsKey(arr[k])){
//                        map.put(arr[k],map.get(arr[k])+1);
//                        }
//                    else{
//                        map.put(arr[k],1);
//                    }
//                }
//                for(char check:map.keySet()){
//                    if(map.get(check)>2){
//                        ch=false;
//                        break;
//                    }
//                }
//                if(ch){
//                    int len=j-i+1;
//                    if(max_len<len){
//                        max_len=len;
//                    }
//
//                }
//            }
//        }
//        System.out.print(max_len);// take little help but give 40 minutes

//int [] arr={1,2,3,4,5};
//int left=0;
//int right=1;
//while(left<arr.length){
//    if(right==arr.length){
//        break;
//    }
//    else if((arr[left]^arr[right])==6){
//        System.out.println(arr[left]+" "+arr[right]);
//        right++;
//    }
//    else if(right==arr.length-1){
//        left++;
//        right=left+1;
//
//    }
//    else{
//        right++;
//    }
//
//}

        String s = "abbaca";
        Deque<Character> stack = new ArrayDeque<>();
            for (char ch : s.toCharArray()) {

                if (!stack.isEmpty() && stack.peek() == ch) {
                    stack.pop();
                } else {
                    stack.push(ch);
                }
            }

            }

    }

