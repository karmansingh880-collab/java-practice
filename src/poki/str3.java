package poki;

import java.util.Arrays;



public class str3 {

    public static void main(String[] args) {
//        int[] arr={1,4,5,6,2,5,5};
//        int num=0;
//        int sum=0;
//        int[] new_arr=new int[arr.length];
//        for(int i=0;i<arr.length;i++){
//            sum+=arr[i];
//            new_arr[i]=sum;
//        }
//        System.out.print(Arrays.toString(new_arr));
//
//        int left=1;
//        int right=4;
//        if(left==0){
//            System.out.println(new_arr[right]);
//        }
//        else{
//            {
//                System.out.println(new_arr[right]-arr[left]);
//            }
//        }
int[] arr={1, 3, 5, 2, 2};
int left_sum=0;
int right_sum=0;
for(int i=0;i<arr.length;i++){
    for(int o=0;o<i;o++){
        left_sum+=arr[o];
    }
    for(int p=i;p<arr.length;p++){
        right_sum+=0;
    }
    if(left_sum==right_sum){
        System.out.print("equili is available");
        break;
    }
    else{
        System.out.print("no equili");
    }
}

    }
}

