//package poki;
//
//import java.util.*;
//
//class Mystack{
//    int[] arr;
//    int top;
//    Mystack(int size){
//        arr=new int[size];
//        top=-1;
//    }
//    void push(int x){
//        arr[++top]=x;
//
//    }
//    int pop(){
//        return arr[top--];
//    }
//    int peek(){
//        return arr[top];
//    }
//    boolean isempty(){
//        return arr[top]==-1;
//    }
//}
//
//public class str_stack1 {
//    public static void main(String[] args){
//        String s="([)]";
//        Deque<Character> stack=new ArrayDeque<>();
//        for(char a:s.toCharArray()){
//            stack.push(a);
//        }
//        boolean check=false;
//        while(!stack.isEmpty()){
//            char top=stack.peek();
//            char peek=' ';
//            if (( peek == ')' && top == '(') ||
//                    (peek == ']' && top == '[') ||
//                    (peek == '}' && top == '{')) {
//                stack.pop();
//                check = true;
//            }
//            else{
//                check=false;
//            }
//        }
//        if (check){
//            System.out.print("true");
//        }
//        else{
//            System.out.print("false");
//        }
//    }
//
//}
