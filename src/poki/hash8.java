package poki;
import java.util.Arrays;
import java.util.HashMap;

public class hash8 {
//    public static void reverse(int[] arr,int l, int r) {
//        while(l<r){
//            int temp=arr[l];
//            arr[l]=arr[r];
//            arr[r]=temp;
//            l++;
//            r--;
//    }}
//    public static void rotate(int[] arr, int k){
//        int n=arr.length;
//        k%=arr.length;
//        reverse(arr,0,n-1);
//        reverse(arr,0,k-1);
//        reverse(arr,k,n-1);
//
//    }
    public static void main(String[] args) {
//        int[] arr = {1, 2, 3, 4, 5};
//        int left = 0;
//        int right = arr.length - 1;
//
//        while (left < right) {
//            int temp = arr[left];
//            arr[left]=arr[right];
//            arr[right]=temp;
//            left++;
//            right--;
//
//        }
//        System.out.print(Arrays.toString(arr));


//        int[] arr={0,2,0,5,4,0};
//        int right=0;
//        int [] new_arr=new int[arr.length];
//        int insert=0;
//        while(right<arr.length){
//            if(arr[right]!=0){
//                new_arr[insert]=arr[right];
//                insert++;
//                right++;
//            }
//            else{
//                right++;
//            }
//        }
//        System.out.println(Arrays.toString(new_arr));

//        int [] arr={1,2,3,4,5,6,7,7,8};
//        int k=4;
//        int sum=0;
//        for(int i=0;i<k;i++){
//            sum+=arr[i];
//        }
//        for(int j=k;j<arr.length;j++){
//            sum=sum-arr[j-k]+arr[j];
//        }
//        System.out.print(sum);

//        int[] arr={9,6,4,2};
//        int[] new_arr=new int[arr.length];
//        int insert=0;

//        for(int i=0;i<arr.length;i++){
//            insert+=arr[i];
//            new_arr[i]=insert;
//        }
//        System.out.print(Arrays.toString(new_arr));
//
//        int o=2;
//        int h=3;
//        if(o==0){
//            System.out.println(new_arr[h]);
//        }
//        else{
//            System.out.println(new_arr[h]-new_arr[o]);

//        int[] arr = {1, 2, 2, 4, 5, 6, 5};
//        int k = 4;
//
//        rotate(arr, k);
//
//        System.out.println(Arrays.toString(arr));

//        HashMap<Integer,Integer> map=new HashMap<>();
//        for(int n:arr){
//            if(map.containsKey(n)){
//            map.put(n,map.get(n)+1);
//        }else{
//            map.put(n,1);
//        }
//        }
//        for(int key:map.keySet()){
//            System.out.println(key+":"+map.get(key));
//        }

//        int[] arr={1,2,3,4,0,-1};
//
//        int left_sum=0;
//        int right_sum=0;
//
//        for(int i=0;i<arr.length;i++){
//
//            for(int j=0;j<i;j++){
//                left_sum+=arr[j];
//            }
//            for(int k=i;k<arr.length;k++){
//                right_sum+=arr[k];
//            }
//        }
//        if(left_sum==right_sum){
//            System.out.println("arr is equilibrium");
//
//        }
//        else{
//            System.out.println("arr is equilibrium");
//        }

//        main logic of anagram i know till now is tske 2 string or numberand sort them boht and then compare if qual angram else not
// another like to convert each cahracter intpo hashmap and then compare with another if ky position and freq both contains in each other for all then it will be angram
   int[] arr={1,3,5,7};
   int[] new_arr=new int[arr.length];
   int insert=0;
   int prod=1;

   for(int i=0;i<arr.length;i++){

       for(int j=0;j<arr.length;j++){
           if(i!=j){
               prod*=arr[j];

           }

       }
       new_arr[insert]=prod;
       insert++;
       prod=1;
   }
   System.out.print(Arrays.toString(new_arr));

//   in part 5 main debig error is its start from int min but using arr[0] in max will be faster
    }
}

