package poki;
import java.util.*;

public class str6 {
    public static void main(String[] args){
//        String s="hello";
//        char[] arr=s.toCharArray();
//        Stack<Character> map=new Stack<>();
////        map.push(30);
////        map.push(20);
////        map.push(10);
////        map.pop();
////        System.out.print(map);
//        for(char i:arr){
//            map.push(i);
//        }
//
//        while(!map.isEmpty()){
//            System.out.print(map.pop());
//        }

//        int[] arr={1,0,5,0,3,0,4,0};
//        int num=0;
//        int[] new_arr=new int[arr.length];
//        int insert=0;
//        while(num<arr.length){
//            if(arr[num]!=0){
//                new_arr[insert]=arr[num];
//                insert++;
//                num++;
//            }
//            else{
//                num++;
//            }
//        }

//        int[] arr={1,2,2,3,3,3,4,4,4,4};
//        LinkedHashSet<Integer> map=new LinkedHashSet<>();
//        for(int new_arr:arr){
//            map.add(new_arr);
//        }
//        System.out.print(map);

//        int[] arr={1,2,3,4,5,56};
//        int left=0;
//        int right=arr.length-1;
//        while(left<right){
//            int temp=arr[left];
//            arr[left]=arr[right];
//            arr[right]=arr[left];
//            left++;
//            right--;
//        }

//        HashMap<Integer,Integer> map=new HashMap<>();
//        int[] arr={4,2,4,3,2,4,5};
//        for(int num:arr){
//            if(map.containsKey(num)){
//                map.put(num,map.get(num)+1);
//            }
//            else{
//                map.put(num,1);
//            }
//        }
//        int max=0;
//        int answer=-1;
//        for(int ma:map.keySet()){
//            if(map.get(ma)>max){
//                max=map.get(ma);
//                answer=ma;
//            }
//        }
//        for distinct use hashset in earlier problem

//        int[] arr={1,2,3,4,6,8,10};
//        int left=0;
//        int right=arr.length-1;
//        while(left<arr.length){
//            if(arr[right]+arr[left]==10){
//                System.out.println("pairs are "+ arr[left] +"  "+ arr[right]);
//                left++;
//                right=arr.length-1;
//
//            }
//            else if(right==0){
//                right=arr.length-1;
//                left++;
//            }
//            else{
//                right--;
//            }
//        }
//        int [] arr={2,5,1,8,2,9,1};
//        int sum=0;
//        int max=0;
//        int k=3;
//        for(int i=0;i<arr.length;i++){
//            if(i<k){
//                sum+=arr[i];
//                max=sum;
//            }
//            else if(k<arr.length){
//                sum=sum-arr[i-k]+arr[i];
//                if(max<sum){
//                    max=sum;
//                }
//            }
//        }
//        Deque<Integer> stack=new ArrayDeque<>();
//        stack.push(10);
//        stack.push(20);
//        stack.push(30);
//        System.out.println(stack);
//        stack.pop();
//        System.out.println(stack);
//        System.out.println(stack.peek());
//        System.out.println(stack.isEmpty());

//        String s="hello";
//        char[] arr=s.toCharArray();
//        Deque<Character> stack=new ArrayDeque<>();
//        for(char n:arr){
//            stack.push(n);
//        }
//
//        StringBuilder result = new StringBuilder();
//
//        while (!stack.isEmpty()) {
//            result.append(stack.pop());
//        }
//
//        System.out.print(result);
//        String s = "[{()}]";
//        char[] arr = s.toCharArray();
//
//        Deque<Character> stack = new ArrayDeque<>();
//
//        for (char ch : arr) {
//
//            // Opening bracket → remember it
//            if (ch == '(' || ch == '[' || ch == '{') {
//                stack.push(ch);
//            }
//
//            // Closing bracket → check the most recent opening bracket
//            else {
//                if (stack.isEmpty()) {
//                    System.out.println(false);
//                    return;
//                }
//
//                char top = stack.pop();
//
//                if ((ch == ')' && top != '(') ||
//                        (ch == ']' && top != '[') ||
//                        (ch == '}' && top != '{')) {
//
//                    System.out.println(false);
//                    return;
//                }
//            }
//        }
//
//        System.out.println(stack.isEmpty());





    }
}
