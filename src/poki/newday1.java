package poki;
import java.util.*;


//class Mystack1{
//    int [] arr;
//    int top;
//    Mystack1(int size){
//        arr=new int[size];
//       top=-1;
//    }
//    void push(int value){
//        top++;
//        arr[top]=value;
//    }
//    int pop(){
//int value=arr[top];
//        top--;
//        return value;
//    }
//    int peek(){
//        return arr[top];
//    }
//
//    boolean isEmpty(){
//        return top==-1;
//    }
//}
//class Solution {
//    public int singleNumber(int[] nums) {
//        int result=0;
//        for(int i=0;i<nums.length;i++){
//            result^=nums[i];
//        }
//        return result;
//    }
//}





public class newday1 {
    public static void main(String[] args){
//        int[] arr={2, 1, 3, 2, 4, 1};
//        int k=3;
//        int max=Integer.MIN_VALUE;
//        int sum=0;
//        for(int i=0;i<k;i++){
//            sum+=arr[i];
//        }
//        if(sum>max){
//            max=sum;
//        }
//        for(int i=k;i<arr.length;i++){
//            sum=sum-arr[i-k]+arr[i];
//            if(sum>max){
//                max=sum;
//            }
//        }
//        System.out.print(max);
//
//
//        Mystack1 s=new Mystack1(2);
//        s.push(10);
//        System.out.print(s.isEmpty());

//        String s="hello";
//        char[] c=s.toCharArray();
//        Deque<Character> sr=new ArrayDeque<>();
//        for(char o:c){
//            sr.push(o);
//        }
//
//        while(!sr.isEmpty()){
//            System.out.print(sr.pop());
//
//        }

//        String s="abbaca";
//        Deque<Character> sr=new ArrayDeque<>();
//        char[] c=s.toCharArray();
//        for(int i=0;i<c.length;i++){
//            if(sr.isEmpty()){
//                sr.push(c[i]);
//            }
//            else if(sr.peek()==c[i]){
//                sr.pop();
//            }
//            else{
//                sr.push(c[i]);
//            }
//        }
//        String result="";
//        while(!sr.isEmpty()){
//        result=sr.pop()+result;
//        }
//        System.out.print(result);

//        HashSet<Character> map=new HashSet<>();
//
//        String s="abcabcbdb";
//        char[] arr=s.toCharArray();
//        boolean check=false;
//        for(char c:arr){
//            if (map.contains(c)){
//                continue;
//            }
//            else{
//                map.add(c);
//            }
//        }
//        System.out.print(map.size());


//        int[] customers = {2, 1, 3, 2, 1, 1, 4, 2};
//        int num = 7;
//        int max_len=Integer.MIN_VALUE;
//
//        for(int i=0;i<customers.length;i++){
//            for(int j=i;j<customers.length;j++){
//                int sum=0;
//                for(int k=i;k<=j;k++){
//                    sum+=customers[k];
//                }
//                if(sum<=7){
//                    int len=j-i+1;
//                    if(max_len<len){
//                        max_len=len;
//                    }
//                }
//            }
//        }
//        System.out.print(max_len);



//String s="abcabcbb";
//HashMap<Character,Integer> map=new HashMap<>();
//int max_len=Integer.MIN_VALUE;
//
//int left=0;
//int right=0;
//char[] arr=s.toCharArray();
//while(right<arr.length){
//    if(map.containsKey(arr[right])) {
//        map.put(arr[right], map.get(right));
//        int len = right - left + 1;
//        if (len > max_len) {
//            max_len = len;
//        }
//        left++;
//    }
//    else{
//        map.put(arr[right],right);
//        int len = right - left + 1;
//        if (len > max_len) {
//            max_len = len;
//        }
//        right++;
//
//    }
//}
//System.out.print(max_len);

        String s=")(){}";
        char[] arr=s.toCharArray();
        Deque<Character> stack=new ArrayDeque<>();
        for(int c=0;c<arr.length;c++){

            if(stack.isEmpty()){
                stack.push(arr[c]);

            }
            else if(stack.peek()=='('&& arr[c]==')' ||
                    stack.peek()=='{'&& arr[c]=='}' ||
                    stack.peek()=='['&& arr[c]==']'){
                stack.pop();
            }
            else{
                if(stack.isEmpty()){
System.out.print("not valid");
                }
            }
            }
        if(stack.isEmpty()) {
                System.out.print("valid");
        }
        else{
            System.out.print("not valid");
        }



        }
}
