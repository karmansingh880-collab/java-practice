package poki;
import java.util.*;

//class Mystack{
//    int top;
//    int[] arr;
//    int size;
//    Mystack(int size){
//        arr=new int[size];
//        top=-1;
//    }
//    void push(int value){
//        top++;
//        arr[top]=value;
//    }
//    int pop(){
//
//        return arr[top--];
//    }
//    int peek(){
//        return  arr[top];
//    }
//    boolean isEmpty(){
//        return top==-1;
//    }
//    boolean isFull(){
//        return top==arr.length-1;
//    }
//}

public class str_stack {
    public static void main(String[] args){
//        int[] arr={1, 0, 4, 0, 6, 7, 0, 2};
//        int[] new_arr=new int[arr.length];
//        int num=0;
//        int insert=0;
//        while(num<arr.length){
//            if(arr[num]!=0){
//                new_arr[insert]=arr[num];
//                insert++;
//                num++;
//            }
//            else {
//                num++;
//            }
//        }
//        System.out.print(Arrays.toString(new_arr));

//        int[] arr={3, 8, 2, 9, 4, 7};
//        int left=0;
//        int right=1;
//        while(left<arr.length){
//            if (right==arr.length){
//                break;
//            }
//            else if(arr[left]+arr[right]==11){
//                System.out.println(arr[left]+" "+arr[right]);
//                left++;
//                right=left+1;
//            }
//            else if(right==arr.length-1){
//                left++;
//                right=left+1;
//            }
//            else{
//                right++;
//            }
//        }

//        Mystack s=new Mystack(2);
//        s.push(32);
//        s.push(87);

//        s.isFull();
//        int [] arr={1,2,1,2,3,4,4};
//        int result=0;
//        for(int i=0;i<arr.length;i++){
//            result^=arr[i];
//        }
//        System.out.print(result);

//        int[] arr={1,1,1,3,3,4,3,2,4,2};
//        HashSet<Integer> map=new HashSet<>();
//        boolean check=false;
//        for(int i:arr){
//            if(map.contains(i)){
//                check=true;
//            }
//            else{
//                map.add(i);
//            }
//        }
//        System.out.print(check);

//        int[] arr={4,1,2};
//        int[] arr1={1,3,4,2};
//
//        int[] new_arr=new int[arr.length];
//
//        for(int i=0;i<arr.length;i++) {
//            new_arr[i] = -1;
//            for (int j = 0; j < arr1.length; j++) {
//
//                if(arr[i]==arr1[j]) {
//                    if(j==arr.length){
//                        break;
//                    }
//                    else if (arr[i] < arr1[j+1]) {
//                        new_arr[i] = arr1[j+1];
//                        break;
//
//                    }
//
//                }
//            }
//        }
//
//        System.out.print(Arrays.toString(new_arr));

//        int[] arr={4, 1, 7, 3, 6, 2};
//        int left=0;
//        int right=1;
//        while(left<arr.length){
//            if(right==arr.length){
//                left++;
//                right=left+1;
//            }
//            else if(left<right){
//                if(arr[left]+arr[right]==9){
//                    System.out.println(arr[left]+" "+arr[right]);
//                    right++;
//                }
//                else{
//                    right++;
//                }
//            }
//            else{
//                right++;
//            }
//        }
// for prqoblem 10 i wil check if if (arr[i] == arr[i + 1]) then remove these char and make a new one string and check same as until thier i not any same char after next
//for problem 11 i will say that first i will do divid string into char and then find the total length if it is odd then i will do hashmap in whihc in mupltiple char if only 1 element frequency is 1 and other have more than 2 , 4 6 , 8 even ones then it will say palindromer and for even i will do same but check all char have 2, 4,6 and more same char element



    }
}
