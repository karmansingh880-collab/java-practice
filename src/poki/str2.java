package poki;

import java.util.Arrays;

public class str2 {
    public static void main(String[] args) {
//        int[] arr = {1, 2, 3, 4, 5};
//        int sum=0;
//        int k=3;
//        int max=0;
//        for (int i = 0; i < k; i++) {
//            sum+=arr[i];
//        }
//        for(int i=k;i<arr.length;i++){
//            sum=sum+arr[i]-arr[i-k];
//            if(max<sum){
//                max=sum;
//            }
//        }

//        int[] arr={-1,2,3,-4,5};
//        int k=3;
//        int[] new_arr=new int[arr.length-k+1];
//        for(int i=0;i<arr.length;i++){
//            int value
//            if(arr[i]<0){
//                new_arr[i]=arr[i];
//                break;
//
//            }
//            for(int j=k;j<arr.length;j++){
//                if(arr[j]<0){
//                    int value=arr[j]+arr[j+k-1];
//                }
//                    new_arr[j]=arr[j];
//                    break;
//            }
//        }
//
//
//        System.out.print(max);

//
//        int[] arr = {1, 2, 0, 0, 2};
//        int sum=0;
//        int k=3;
//        int min_value=0;
//        for (int i = 0; i < k; i++) {
//            sum+=arr[i];
//        }
//        min_value=sum;
//
//
//        for(int i=k;i<arr.length;i++){
//            sum=sum+arr[i]-arr[i-k];
//            if (min_value>sum){
//                min_value=sum;
//            }
//        }
//        System.out.print(min_value);

//        int[] arr={1,2,3};
//        int x=3;
//        int max=0;
//        int count=0;
//        for(int i=0;i<arr.length;i++){
//
//            for(int j=0;j<arr.length;j++){
//                int sum=0;
//
//                for(int k=i;k<=j;k++){
//                    sum+=arr[k];
//
//                    if(x<sum){
//                        count+=1;
//                        System.out.println(count);
//                    }
//                }
//                System.out.println();

//            }
//        }
//        int[] arr = {12, -1, -7, 8, -15, 30, 16, 28};
//        int k = 3;
//        int insert = 0;
//        int[] new_arr = new int[arr.length];
//        for (int i = 0; i < arr.length-k+1; i++) {
//            boolean found = false;
//            for (int j = i; j < k + i; j++) {
//                if (arr[j] < 0) {
//                    new_arr[insert] = arr[j];
//                    insert++;
//                    found = true;
//                    break;
//                }
//            }
//            if (!found) {
//                new_arr[insert] = 0;
//                insert++;
//            }
//
//
//
//        }
//        System.out.print(Arrays.toString(new_arr));

//        String n="tommy";
//        char[] arr=n.toCharArray();
//        int left=0;
//        int right=arr.length-1;
//        while(left<right){
//            char temp=arr[left];
//            arr[left]=arr[right];
//            arr[right]=temp;
//            left++;
//            right--;
//        }
////
////
////
////        int k=n.length();
////        System.out.print(n.charAt((2)));
//        String reversed = new String(arr);
//        System.out.println(reversed);
//
//
//        String rev="";
//        for(int i=n.length()-1;i>=0;i--){
//            System.out.print(n.charAt(i));
//        }
//        if(reversed.equals(n)){
//            System.out.println("palindrome");
//        }
//        else{
//            System.out.println("no");
//        }
//
//        int count_vow=0;
//        int conso_coun=0;
//        int digit_count=0;
//        for(int i=0;i<n.length();i++){
//            char x=n.charAt(i);
//            if(x=='a'|| x=='e'|| x=='i'|| x=='o' ||x=='u'){
//                count_vow++;
//            }
//            else if(n.contains("123456789")){
//                digit_count++;
//            }
//            else{
//                conso_coun++;
//            }
//        }
//
//        System.out.println(conso_coun);
//
//        System.out.println(count_vow);

//        int[] arr={1,2,3,4};
//
//        int[] new_arr=new int[arr.length];
//        int insert=0;
//        for(int i=0;i<arr.length;i++){
//            int prod=1;
//            for(int j=0;j<arr.length;j++){
//                if(arr[i]!=arr[j]){
//                    prod*=arr[j];
//
//                }
//
//
//            }
//            new_arr[insert] = prod;
//            insert++;
//            }
//        System.out.print(Arrays.toString(new_arr));

//        int[] arr = {16, 17, 4, 3, 5, 2};
//        int right=arr.length-1;
//        int[] new_arr=new int[arr.length];
//        int insert=0;
//        int max=0;
//        while(right>0){
//            if(arr[right]>max){
//                max=arr[right];
//
//                new_arr[insert] = arr[right];
//            insert++;
//            right--;
//            }
//            else{
//                right--;
//            }
//        }

        int[] arr={1,1,2,3,4,4,3};
        int [] new_arr=new int[arr.length];
        int insert=0;

        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    new_arr[insert] = arr[i];
                insert++;
                break;
                }
            }
        }
        System.out.print("Duplicate elements are: "+Arrays.toString(new_arr));
    }
}
