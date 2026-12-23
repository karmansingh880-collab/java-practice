package poki;
import java.util.*;


//public int evalRPN(String[] tokens) {
//
//    Deque<Integer> stack = new ArrayDeque<>();
//
//    for (int i = 0; i < tokens.length; i++) {
//
//        String token = tokens[i];
//
//        if (token.equals("+") || token.equals("-") ||
//                token.equals("*") || token.equals("/")) {
//
//            int a1 = stack.pop(); // right operand
//            int a2 = stack.pop(); // left operand
//
//            int result = 0;
//
//            if (token.equals("+")) {
//                result = a2 + a1;
//            }
//            else if (token.equals("-")) {
//                result = a2 - a1;
//            }
//            else if (token.equals("*")) {
//                result = a2 * a1;
//            }
//            else {
//                result = a2 / a1;
//            }
//
//            stack.push(result);
//
//        } else {
//            int num = Integer.parseInt(token);
//            stack.push(num);
//        }
//    }
//
//    return stack.pop();
//}

public class rev1 {
    public static void main(String[] args) {
//        String s = "abbaca";
//        char[] arr = s.toCharArray();
//        Deque<Character> stack = new ArrayDeque<>();
//        for (int i = 0; i < arr.length; i++) {
//            if (stack.isEmpty()) {
//                stack.push(arr[i]);
//            } else if (stack.peek() == arr[i]) {
//                stack.pop();
//            } else {
//                stack.push(arr[i]);
//            }
//        }
//        while(!stack.isEmpty()){
//            System.out.print(stack.removeLast());
//        }

//        int[] arr={2,7,11,15};
//        HashMap<Integer,Integer> map= new HashMap<>();
//        for(int i=0;i<arr.length;i++){
//            if(map.containsKey(arr[i])){
//                map.put(i,map.get(i)+1);
//            }
//            else{
//                map.put(i,1);
//            }
//        }
//        for(Map.Entry<Integer, Integer> entry : map.entrySet()){
//            int num=9-entry.getKey();
//            if(map.containsKey(num)){
//                System.out.print(map.get(num)+ " ");
//            }
//        }
//                int[] arr = {2, 7, 11, 15};
//                int target = 9;
//
//                HashMap<Integer, Integer> map = new HashMap<>();
//
//                for (int i = 0; i < arr.length; i++) {
//                    int needed = target - arr[i];
//
//                    if (map.containsKey(needed)) {
//                        System.out.println(map.get(needed) + " " + i);
//                        return;
//                    }
//
//                    map.put(arr[i], i);
//                }
//        int[] arr={1,2,3,4,5};
//        int k=3;
//        int max=Integer.MIN_VALUE;
//        int sum=0;
//        for(int i=0;i<k;i++){
//            sum+=arr[i];
//        }
//        if(sum>max){
//            max=sum;
//        }
//        for(int j=k; j<arr.length;j++){
//            sum=sum-arr[j-k]+arr[j];
//            if(sum>max){
//                max=sum;
//            }
//        }
//        System.out.print(max);

        String s = "abcabcbb";
        char[] arr = s.toCharArray();
//        int max_len=Integer.MIN_VALUE;
//
//        for(int i=0;i<arr.length;i++){
//            for(int j=i;j<arr.length;j++){
//                boolean check=false;
//                for(int k=i;k<=j;k++){
//                    for(int o=k+1;o<=j;o++){
//                        if(arr[k]==arr[o]){
//                             check=true;
//                             break;
//                        }
//                    }
//                }
//                if(!check){
//                    int len=j-i+1;
//                    if(max_len<len){
//                        max_len=len;
//                    }
//                }
//            }
//        }
//        System.out.print(max_len);
//        int left = 0;
//        int maxLen = 0;
//        HashSet<Character> set = new HashSet<>();
//
//        for (int right = 0; right < arr.length; right++) {
//
//            if(arr[left]==arr[right]){
//                while(arr[left]==arr[right])
//            }
//        }
//        String s = "abcabcbb";
//
//        HashSet<Character> set = new HashSet<>();
//
//        int left = 0;
//        int right = 0;
//        int max = 0;
//
//        while (right < s.length()) {
//
//            if (!set.contains(s.charAt(right))) {
//                set.add(s.charAt(right));
//                right++;
//
//                if (set.size() > max) {
//                    max = set.size();
//                }
//            } else {
//                set.remove(s.charAt(left));
//                left++;
//            }
//        }
//
//        System.out.println(max);

//        int[] num1 = {4, 1, 2};
//        int[] num2 = {1, 3, 4, 2};
//        int [] new_arr=new int[num1.length];
//        for (int i = 0; i < num1.length; i++) {
//            new_arr[i]=-1;
//            for (int j = 0; j < num2.length; j++) {
//                if (num1[i]==num2[j]){
//
//                    for(int o=j;o<num2.length;o++){
//                        if(num2[o]>num2[j]){
//                            new_arr[i]=num2[o];
//                            break;
//                        }
//                    }
//
//                }
//
//            }
//
//        }
//        System.out.print(Arrays.toString(new_arr));

//        int[] arr1={73,74,75,71,69,72,76,73};
//        int []new_arr=new int[arr1.length];
//        Deque<Integer> stack=new ArrayDeque<>();
//        for(int i=0;i<arr1.length;i++){
//            while(!stack.isEmpty() && arr1[stack.peek()]<arr1[i]){
//                int prev=stack.pop();
//                new_arr[prev]=i-prev;
//            }
//            stack.push(i);
//        }
//        System.out.print(Arrays.toString(new_arr));

        String  [] arr1={"2","1","+","3","*"};
        Deque<Integer> stack=new ArrayDeque<>();



//        for(int i:arr1){
//
//            if(stack.size()>=2){
//                if(arr[i]=='+')
//            }
//
        }
    }


