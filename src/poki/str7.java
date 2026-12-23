package poki;
import java.util.*;



public class str7 {
    class Mystack {
        int[] arr;
        int top;

        Mystack(int size) {
            arr = new int[size];
            top = -1;
        }

        boolean isEmpty() {
            return top == -1;
        }

        void push(int value) {

            if (top == arr.length - 1) {
                System.out.println("Stack Overflow");
                return;
            }

            top++;
            arr[top] = value;
        }

        int pop() {

            if (isEmpty()) {
                System.out.println("Stack Underflow");
                return -1;
            }

            int value = arr[top];
            top--;

            return value;
        }

        int peek() {

            if (isEmpty()) {
                System.out.println("Stack is empty");
                return -1;
            }
            return arr[top];
        }
    }

        public static void main(String[] args) {
//        int[] arr={3, 5, 3, 2, 5, 7, 2, 5};
//        HashMap<Integer,Integer> map=new HashMap<>();
//        for(int a:arr){
//            if (map.containsKey(a)){
//                map.put(a,map.get(a)+1);
//
//            }
//            else{
//                map.put(a,1);
//            }
//        }
//        int max=0;
//        int answer=-1;
//        for(int i:map.keySet()){
//            if(map.get(i)>max){
//                max=map.get(i);
//                answer=i;
//            }
//        }
//        System.out.print(answer+":"+max);
//
//        int [] arr={1, 3, 4, 6, 8, 10, 13};
//        int left=0;
//        int right=arr.length-1;
//        while(left<arr.length){
//            if(arr[left]+arr[right]==14){
//                System.out.println(arr[left]+"and"+arr[right]);
//                left++;
//                right--;
//            }
//            else if(right==0){
//                left++;
//                right=arr.length-1;
//            }
//            else{
//                right--;
//            }
//        }
//        String s="aabbccdde";
//        HashMap<Character,Integer> map=new HashMap<>();
//        for(char t:s.toCharArray()){
//            if (map.containsKey(t)){
//                map.put(t,map.get(t)+1);
//            }
//            else{
//                map.put(t,1);
//            }
//        }
//        int max=0;
//        char answer=' ';
//        for(char i:map.keySet()){
//            if(map.get(i)==1){
//                max=map.get(i);
//                answer=i;
//            }
//        }
//        System.out.print(answer);

            Deque<Integer> stack = new ArrayDeque<>();
//      stack.push(5);
//      stack.push(10);
//      stack.push(15);
//      stack.push(20);
//      System.out.println("top:"+stack.peek());
//      System.out.println("size:"+stack.size());
//      System.out.println("contents:"+stack);

//        stack.push(10);
//        stack.push(20);
//        stack.pop();
//        stack.push(30);
//        stack.push(40);
//        stack.pop();
//        stack.push(50);
//        stack.peek();
//        System.out.println("peek:"+stack.peek());
//        System.out.println("size:"+stack.size());
//           5=101, 3=011

//     int a=12;
//     int b=7;
//     System.out.print(a^b);
//            int[] arr={2,3,2,4,4};
//            int result = 0;
//
//            for(int i = 0; i < arr.length; i++){
//                result = result ^ arr[i];
//            }
//            System.out.print(result);

//            String s="developer";
//            char[] arr=s.toCharArray();
//            for(int i=0;i<arr.length;i++){
//                if(i%2==0){
//                    System.out.println(arr[i]);
//                }
//            }
//            String s="abcdef";
//            char[] arr=s.toCharArray();
//            char result=' ';
//            int left=0;
//            int right=arr.length-1;
//            while(left<right){
//                char temp=arr[left];
//                arr[left]=arr[right];
//                arr[right]=temp;
//                left++;
//                right--;
//            }
//            System.out.print(arr);

//            int [] arr={2, 5, 1, 8, 2, 9, 1, 5};
//            int num=0;
//            for(int i=0;i<arr.length;i++){
//                int sum=0;
//                for(int j=i;j<arr.length;j++){
//                    sum+=arr[j];
//
//                    if(sum<=15){
//                        int len=j-i+1;
//                        if(len>num){
//                            num=len;
//                        }
//                    }
//                }
//            }
//            System.out.print(num);
//            int[] arr={1,2,3,4,5,6};
//            int sum=0;
//            for(int i=0;i<arr.length-2;i++){
//                for(int j=i+1;j<arr.length-1;j++){
//                    for(int k=j+1;k<arr.length;k++){
//                        if(arr[i]+arr[j]+arr[k]==10){
//                            System.out.println(arr[i]+ " "+arr[j]+ " "+arr[k]);
//                        }
//                    }
//                }
//            }




        }
    }


