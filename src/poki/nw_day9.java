package poki;
import java.util.*;

public class nw_day9 {
    public static void main(String[] args){
//        int [] arr={2,1,5,7,6,4};
//        int k=3;
//        int sum=0;
//        int max_sum=Integer.MIN_VALUE;
//        for(int i=0;i<arr.length;i++){
//            if(i<k){
//                sum+=arr[i];
//            }
//            if(sum>max_sum){
//                max_sum=sum;
//            }
//            else if(k<arr.length){
//                sum=sum+arr[i]-arr[i-k];
//                if(sum>max_sum){
//                    max_sum=sum;
//                }
//            }
//        }
//        System.out.print(max_sum);

//        String s1="m!@#$%^&*ad3514354am!@#$%^&*";
//String ans1="";
//        for(char ch:s1.toCharArray()){
//            if(Character.isLetter(ch)){
//                ans1+=ch;
//            }
//        }
//
//        char[] k=s1.toCharArray();
//
//        int left=0;
//        int right=k.length-1;
//        while(left<right){
//            char temp=k[left];
//            k[left]=k[right];
//            k[right]=temp;
//            left++;
//            right--;
//        }
//        String ans="";
//        for(char ch:k){
//            if(Character.isLetter(ch)){
//                ans+=ch;
//            }
//        }
//        if(ans1.equals(ans)){
//            System.out.print("TRUE");
//        }
//        else {
//            System.out.print("FALSE");
//        }


        //reverse in 2 pointers is done in palindrome

        int [] arr={1,0,1,1,1,1,1,1,0,1,1,1,1,1};
        int old_count=0;
        int max_count=0;
        int zero_count=0;

        int left=0;
        int right=0;

        int max_length=0;


        int old=0;


        int len=0;

        int old_zero=0;
        int new_zero=0;

        int old_new=0;






        HashMap<Integer,Integer> map= new HashMap<>();
        for(int a:arr){
            if(arr[a]==1) {
                if (map.containsKey(a)) {
                    map.put(a, map.get(a) + 1);
                } else {
                    map.put(a, 1);
                }
            }
        }
        while(left<arr.length){
            if(right==arr.length || left==arr.length){
                break;
            }
            else if((arr[left]==0) &&(arr[right]==0)){
                old_count=0;
                left++;
                right++;

            }
            else if((arr[left]==1) &&(arr[right]==1)){
                old_count++;
                right++;
                if(max_count<old_count){
                    max_count=old_count;
                }
            }
            else if(arr[right]==0){

                zero_count++;
                old_zero=new_zero;
                new_zero=zero_count;

                old=old_count;

                left=right;
                right++;
                int new_count=0;

                while(arr[right]!=0){
                    old_count++;
                    new_count++;
                    right++;
                    if(right==arr.length || left==arr.length){
                        break;
                    }

                }
                if(old_zero==new_zero-1){

                    if(old<old_count){
                        len =old_count-new_count;
                        max_count=len;
                    }
                    else {
                        len = old_new - old;
                        max_length=len+old_count;
                        max_count=max_length;
                    }
                    old_new=old_count;


                }
                if(right==arr.length || left==arr.length || (arr[right]==0)){

                    if(max_count<old_count){
                        max_count=old_count;
                    }
                    left=right;
                }
            }
        }
        if(map.get(1)!=null)
            if(map.get(1)==arr.length){
                System.out.print(arr.length-1);
            }
        System.out.print(max_count);
    }
}
