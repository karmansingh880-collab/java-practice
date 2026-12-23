package poki;
import java.util.*;
//class MyStack {
//    int[] arr;
//    int top;          // index of the top element, -1 when empty
//
//    MyStack(int capacity) {  arr=new int[capacity];
//    top=-1;}
//    void push(int x)  {
//        if (top==arr.length-1){
//        throw new RuntimeException("Stack Overflow");
//        }arr[++top]=x;
//    }  // throw if full
//    int pop()         {
//        if (top==-1){
//            throw new RuntimeException("Stack underflow");
//        }
//    return arr[top--];}  // throw if empty
//    int peek()        { return arr[top]; }  // throw if empty
//    boolean isEmpty() { return top==-1; }
//}
//class MinStack {
//
//    Deque<Integer> stack=new ArrayDeque<>();
//    Deque<Integer> min_stack=new ArrayDeque<>();
//    public MinStack() {
//
//    }
//    public void push(int val) {
//        stack.push(val);
//        stack.push(val);
//        if (min_stack.isEmpty() || val <= min_stack.peek()) {
//            min_stack.push(val);
//        }
//    }
//    public void pop( ) {
//        if (min_stack.isEmpty()) {
//            throw new RuntimeException("Stack is empty");
//        }else if(Objects.equals(stack.pop(), min_stack.peek())){
//            min_stack.pop();
//        }
//        }
//    public int top() {
//        if (min_stack.isEmpty()) {
//            throw new RuntimeException("Stack is empty");
//        }return stack.peek();}
//    public int getMin() {
//        if (min_stack.isEmpty()) {
//            throw new RuntimeException("Stack is empty");
//        }return min_stack.peek(); }
//}

public class stack_day2_rev {
    public static void main(String[] args){
//        String s="abbaca";
//        Deque<Character> stack=new ArrayDeque<>();
//        for(char i:s.toCharArray()){
//            if(stack.isEmpty() || i!=stack.peek()){
//                stack.push(i);
//            }else if(stack.peek()==i){
//                stack.pop();
//            }
//        }
//
//        while(!stack.isEmpty()){
//            String  a= String.valueOf(stack.removeLast());
//            System.out.print(a);
//        }
        int[] temps={73,74,75,71};

        int[] ans = new int[temps.length];
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < temps.length; i++) {
            while (!stack.isEmpty() && temps[i] > temps[stack.peek()]) {
                int x=stack.pop();
                ans[x]=i-x;

            }
            stack.push(i);
        }
        System.out.print(Arrays.toString(ans));


    }
//        System.out.println(isValid("()[]{}"));  // true
//        System.out.println(isValid("(]"));      // false
//        System.out.println(isValid("]"));       // false
//        System.out.println(isValid("(("));      // false
//        System.out.println(isValid("([)]"));    // false
        int [] num1={4,1,2};
        int[] num2={1,3,4,2};
//        int[] new_arr=new int [arr1.length];
//        for(int i=0;i<arr1.length;i++){
//            new_arr[i]=-1;
//            for(int j=0;j<arr2.length;j++) {
//
//                 if (arr1[i] == arr2[j]) {if(j==arr2.length-1){
//                     break;
//                 }
//                    else if (arr1[i] < arr2[j + 1]) {
//                        new_arr[i] = arr2[j + 1];
//                        break;
//                    }
//                }
//            }
//        }
//        System.out.print(Arrays.toString(new_arr));


//        Map<Integer, Integer> map = new HashMap<>();
//        Deque<Integer> stack = new ArrayDeque<>();
//
//        for (int num : num2) {
//            while (!stack.isEmpty() && num > stack.peek()) {
//                int t = stack.pop();
//
//                map.put(t, num);
//            }
//
//            stack.push(num);
//        }
//
//        int[] result = new int[num1.length];
//
//        for (int i = 0; i < num1.length; i++) {
//            result[i] = map.getOrDefault(num1[i], -1);
//        }

//    static boolean isValid(String s){
//        char[] arr=s.toCharArray();
//        if(s.length()%2!=0){
//            return false;
//        }
//        Deque<Character> stack=new ArrayDeque<>();
//        for(char i:arr){
//            if (i=='{' || i=='[' || i=='('){
//                stack.push(i);
//            }
//            else{
//                if (stack.isEmpty()) {
//                    return false;
//                }
//                if((stack.peek()=='{' && i=='}') ||
//                        (stack.peek()=='[' && i==']')||
//                        (stack.peek()=='(' && i==')')){
//                    stack.pop();
//                }else{
//                    return false;
//                }
//
//            }
//        }
//
//        return stack.isEmpty();
    }

