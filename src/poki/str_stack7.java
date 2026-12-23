package poki;
import java.util.*;

public class str_stack7 {
    public static void main(String [] args){
//        int[] arr={4, 5, 2, 10, 8};
//        int [] new_arr=new int[arr.length];
//        Deque<Integer> stack=new ArrayDeque<>();
//        for(int i=0;i<arr.length;i++){
//            new_arr[i]=-1;
//            while((!stack.isEmpty()) && (arr[stack.peek()]>arr[i])){
//                int prev=stack.pop();
//                new_arr[prev]=i-prev;
//            }
//            stack.push(i);
//        }
//        System.out.print(Arrays.toString(new_arr));

//        String s="lee(t(c(o)de)";
//        char[] arr=s.toCharArray();
//        boolean[] row=new boolean[arr.length];
//        for(int i=0;i<arr.length;i++) {
//            if (arr[i] == '(') {
//                stack.push(i);
//            } else if (arr[i] == ')') {
//                if (!stack.isEmpty()) {
//                    stack.pop();
//                } else {
//                    row[i] = true;
//                }
//            }
//        }
//        while (!stack.isEmpty()) {
//            row[stack.pop()] = true;
//        }
//
//// Build result
//        StringBuilder result = new StringBuilder();
//
//        for (int i = 0; i < arr.length; i++) {
//            if (!row[i]) {
//                result.append(arr[i]);
//            }
//        }
//
//        System.out.print(result);
//        int[] arr = {1, 2, 3, 4};
//
//        int product = 1;
//        int[] new_arr1 = new int[arr.length];
//
//        for (int i = 0; i < arr.length; i++) {
//            new_arr1[i] = product;
//            product *= arr[i];
//        }
//
//        int product2 = 1;
//        int[] new_arr2 = new int[arr.length];
//
//        for (int j = arr.length - 1; j >= 0; j--) {
//            new_arr2[j] = product2;
//            product2 *= arr[j];
//        }
//
//        int[] new_arr = new int[arr.length];
//
//        for (int i = 0; i < arr.length; i++) {
//            new_arr[i] = new_arr1[i] * new_arr2[i];
//        }
//
//        System.out.println(Arrays.toString(new_arr));
//        int[] arr={73, 74, 75, 71,69,72,76,73};
//        int [] new_arr=new int[arr.length];
//        Deque<Integer> stack=new ArrayDeque<>();
//        for(int i=0;i<arr.length;i++){
//            new_arr[i]=-1;
//            while((!stack.isEmpty()) && (arr[stack.peek()]<arr[i])){
//                int prev=stack.pop();
//                new_arr[prev]=i-prev;
//            }
//            stack.push(i);
//        }
//        System.out.print(Arrays.toString(new_arr));

        int[] arr = {0,1,0,2,1,0,1,3,2,1,2,1};


    }
}
