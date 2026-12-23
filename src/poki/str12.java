package poki;
import java.util.*;

public class str12 {
    public static void main(String[] args){
//        int[] arr={4, 7, 2, 4, 9, 7, 5, 2, 8};
//        LinkedHashMap<Integer,Integer> map=new LinkedHashMap<>();
//        for(int i:arr){
//            if(map.containsKey(i)){
//                map.put(i,map.get(i)+1);
//            }
//            else{
//                map.put(i,1);
//            }
//        }
//        int max=0;
//        int answer=-1;
//        for(int k:map.keySet()){
//            if(map.get(k)==2){
//                max=map.get(k);
//                answer=k;
//            }
//            System.out.print(answer+":"+max);
//            break;


//        for 2 one i will use 2 pointer

//        in 3 questions
//            i will just loop from 0 to arr.length in ehihc have to sum if i<k and make max of that 4 0 to 3 then k to arr.length and compare each then to find the max


//Q4 ouput is 20 as 40 and 30 are popped

//        Deque<Integer> stack=new ArrayDeque<>();
//        stack.push(5);
//        stack.push(10);
//        stack.push(15);
//        System.out.println(stack.peek());
//        stack.pop();
//        stack.push(20);
//        System.out.println(stack.peek());
//        stack.pop();
//        stack.pop();
//        System.out.println(stack.peek());
//        System.out.println(stack.isEmpty());

//        String s = "computer";
//        Deque<Character> stack=new ArrayDeque<>();
//
//        for(char a:s.toCharArray()){
//            stack.push(a);
//        }
//
//        while(!stack.isEmpty()){
//            System.out.print(stack.pop());
//        }

//        int[] arr={7,1,5,3,6,2};
//        Deque<Integer> stack=new ArrayDeque<>();
//        int[] new_arr=new int[arr.length];
//       int left=0;
//       int right=1;
//       while (left<arr.length){
//           new_arr[left]=-1;
//           if(right==arr.length){
//               break;
//           }
//                else if(arr[left]>arr[right]){
//                    new_arr[left]=arr[right];
//                    left++;
//                    right++;
//                }
//
//
//                else{
//                    left++;
//                    right++;
//                }
//        }
//        System.out.print(Arrays.toString(new_arr));

//        for(int i:arr){
//            stack.push(i);
//        }
//        System.out.println(stack);
//        int i=1;
//        while(!stack.isEmpty()){
//            new_arr[0]=-1;
//            new_arr[i]=-1;
//            int drop=stack.pop();
//            if(stack.size()==1){
//                if(stack.peek()>drop){
//                    new_arr[i]=drop;
//                    break;
//                }
//
//            }
//            else if(stack.peek()>drop){
//                new_arr[i]=drop;
//                i++;
//            }
//            else{
//                i++;
//            }
//        }
//        System.out.println(Arrays.toString(new_arr));
//
//        int left=0;
//        int right=arr.length-1;
//        while(left<right){
//            int temp=new_arr[left];
//            new_arr[left]=new_arr[right];
//            new_arr[right]=temp;
//            left++;
//            right--;
//        }
//        System.out.println(Arrays.toString(new_arr));

//        String s="DSA IS FUN";
//
//        StringBuilder k=new StringBuilder(s);
//        k.append("!");
//        System.out.println(k);
//        k.delete(4,5);
//        k.insert(4,"REALLY");
//        System.out.println(k);

//        String s = "abcabcbb";
//        char[] a = s.toCharArray();
//
//        int max_length = 0;
//
//        for (int i = 0; i < a.length; i++) {
//
//            for (int j = i; j < a.length; j++) {
//
//                boolean check = true;
//
//                for (int k = i; k < j; k++) {
//
//                    if (a[k] == a[j]) {
//                        check = false;
//                        break;
//                    }
//                }
//
//                if (check) {
//                    int len = j - i + 1;
//
//                    if (len > max_length) {
//                        max_length = len;
//                    }
//                }
//            }
//        }
//
//        System.out.print(max_length);
//        int []arr = {6, 3, 6, 8, 3, 8, 10};
//        int result=0;
//        for(int i:arr){
//            result^=i;
//        }
//        System.out.print(result);

        int[]arr={2, 5, 2, 7, 5, 9, 7, 4};
        LinkedHashMap<Integer,Integer> map=new LinkedHashMap<>();
        for(int o:arr){
            if(map.containsKey(o)){
                map.put(o,map.get(o)+1);
            }
            else{
                map.put(o,1);
            }
        }
        for(int i:map.keySet()){
            if(map.get(i)==2){
                System.out.println(i);
            }
        }

    }
}
