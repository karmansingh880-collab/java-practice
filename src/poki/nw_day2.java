package poki;
import java.util.*;

public class nw_day2 {
    public static void main(String[] args){
//        Deque<Integer> stack=new ArrayDeque<>();
//        int [] arr={4,5,2,10,8};
//        int []new_arr=new int[arr.length];
//        for(int i=0;i<arr.length;i++){
//            new_arr[i]=-1;
//            while(!stack.isEmpty() && arr[stack.peek()]<arr[i]){
//                int prev=stack.pop();
//                new_arr[prev]=arr[i];
//            }
//            stack.push(i);
//        }
//        System.out.print(Arrays.toString(new_arr));

//        int[] num1={1,2,3,4,5,6};
//        int[] num2={6,5,4,3,2,1,7};
//        // answer is [7,7,7,7,7,7]
//        int []new_arr=new int[num1.length];
//
//        for(int i=0;i<num1.length;i++){
//            new_arr[i]=-1;
//            for(int j=0;j<num2.length;j++){
//                if(num1[i]==num2[j]){
//                    for(int k=j;k<num2.length;k++){
//                        if(num2[j]<num2[k]){
//                            new_arr[i]=num2[k];
//        break;
//                        }
//                    }
//                }
//            }
//        }
//        System.out.print(Arrays.toString(new_arr));

//        int [] arr={73,74,75,71,69,72,76,73};
//        int []new_arr=new int[arr.length];
//        for(int i=0;i<arr.length;i++){
//            new_arr[i]=-1;
//            while(!stack.isEmpty() && arr[stack.peek()]<arr[i]){
//                int prev=stack.pop();
//                new_arr[prev]=i-prev;
//            }
//            stack.push(i);
//        }
//        System.out.print(Arrays.toString(new_arr));

//        int[] arr={2,1,3,2,1,1,4,2};
//        int max_len=Integer.MIN_VALUE;
//
//        int left=0;
//        int right=0;
//        int sum=0;
//
//        while(left<arr.length){
//            if(right==arr.length){
//                break;
//            }
//            sum+=arr[right];
//            if(sum<=7){
//                int len=right-left+1;
//                if(max_len<len){
//                    max_len=len;
//                }
//                right++;
//            }
//            else if(sum>7){
//                sum-=arr[left];
//                left++;
//                right=left;
//            }
//        }
//        System.out.print(max_len);

//        String[] arr={"2","1","+","3","*"};
//        for(int i=0;i<arr.length;i++){
//
//            String token=arr[i];
//            if (token.equals("+") || token.equals("-") ||
//            token.equals("*") || token.equals("/")) {
//
//                int n1=stack.pop();
//                int n2=stack.pop();
//                int result=0;
//                if(arr[i].equals("+")){
//                     result=n1+n2;
//
//                }
//                else if(arr[i].equals("-")){
//                     result=n2-n1;
//                }
//                else if(arr[i].equals("*")){
//                     result=n1*n2;
//                }
//                else{
//                     result=n2/n1;
//                }
//                stack.push(result);
//            }
//            else{
//                int n=Integer.parseInt(arr[i]);
//                stack.push(n);
//            }
//        }
//        return stack.pop();
//        int [] arr={100, 80, 60, 70, 60, 75, 85};
//        Deque<Integer> stack=new ArrayDeque<>();
//
//        int []new_arr=new int[arr.length];
//        for(int i=0;i<arr.length;i++){
//            new_arr[i]=-1;
//            while(!stack.isEmpty() && arr[stack.peek()]>=arr[i]){
//                int prev=stack.pop();
//                new_arr[i]=i-prev;
//            }
//            stack.push(i);
//        }
//        System.out.print(Arrays.toString(new_arr));

    }
}
