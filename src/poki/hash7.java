package poki;

import java.util.Arrays;

public class hash7 {
    public static void main(String[] args) {
//        int[] arr = {1, 2, 3, 4, 5, 6};
//        int k = 3;
//        int sum=0;
//        int new_usm=0;
//        for (int i = 0; i < k; i++) {
//             sum+=arr[i];
//            new_usm=sum;
//
//
//            }
//        for(int j=k;j<arr.length;j++){
//            new_usm=new_usm+arr[j]-arr[j-k];
//        }
//        System.out.print(new_usm);

//
//        int [] arr={2, 3, -8, 7, -1, 2, 3};
//        int sum=0;
//        int main_sum=0;
//        for(int i=0;i<arr.length;i++){
//            sum+=arr[i];
//            if (main_sum<sum){
//                main_sum=sum;
//            }
//            if (sum<0){
//                sum=0;
//            }
//        }
//        System.out.print(main_sum);
//        int[] arr = {16, 17, 4, 3, 5, 2};
//        int max=Integer.MIN_VALUE;
//        int[] new_arr=new int[arr.length];
//        int insert=0;
//        int right=arr.length-1;
//        while(right>=0){
//            if(arr[right]>=max){
//                new_arr[insert]=arr[right];
//                max=arr[right];
//
//                insert++;
//                right--;
//
//                }
//            else{
//                right--;
//
//            }
//        }
//        for(int k=new_arr.length-1;k>=0;k--){
//            if(new_arr[k]!=0){
//                System.out.println((new_arr[k]));
//
//            }


//        int[] arr={1,2,0,3};
//        if(arr.length%2==0) {
//            int mid = (arr.length / 2) + 1;
//        }
//        else{int mid = (arr.length / 2);}
//        int sum_left=0;
//        int sum_right=0;
//
//        for(int i=0;i<mid;i++){
//            sum_left+=arr[i];
//        }
//        for(int j=arr.length-1;j>mid;j--){
//            sum_left+=arr[j];
//        }
//        if(sum_right==sum_left){
//            System.out.print("equilibrium index");
//        }
//        else{
//            System.out.print(" no equilibrium index");
//
//        }

        int[] arr={20,2,20,2,3};
        int m=Integer.MIN_VALUE;
        int n=Integer.MIN_VALUE;
        int o=Integer.MIN_VALUE;

        for(int i=0;i<arr.length;i++){
            if(m<arr[i]){
                o=n;
                n=m;
                m=arr[i];
            }
            else if(n<arr[i] && (arr[i]!=m)){
                o=n;
                n=arr[i];
            }
            else if(o<arr[i]&& (arr[i]!=m && arr[i]!=n)){
                o=arr[i];
            }
        }
        System.out.print(o);
    }
}
