package poki;


import java.util.Arrays;

public class hash9 {
//public static int removeElement(int[] nums, int val){
//    int insert=0;
//    for(int i=0;i<nums.length;i++){
//        if(nums[i]!=val){
//           nums[insert]=nums[i];
//           insert++;
//        }
//    }
//    return insert;
//}
    public static void reverse(int[] nums,int left,int right){
        while(left<right){
            int temp=nums[left];
            nums[left]=nums[right];
            nums[right]=temp;
            left++;
            right--;

        }
    }
    public static void left_rotate(int[] nums, int k){
        k=k%nums.length;
        int n=nums.length;
        reverse(nums,0,n-1);
        reverse(nums,n-k,n-1);
        reverse(nums,0,n-k-1);
    }
















    public static void main(String[] args){
//        int[] arr={1,1,2,2,1,2,3};
//
//        int[] new_arr=new int[arr.length-1];
//        int insert=0;
//        for(int i=0;i<arr.length;i++){
//            boolean duplicate = false;
//
//            for(int j=0;j<i;j++){
//                if(arr[i]==arr[j]){
//                    duplicate = true;
//                    break;
//
//                }
//            }
//            if(!duplicate){
//                new_arr[insert]=arr[i];
//                insert++;
//            }
//        }
//
//        System.out.println(Arrays.toString(new_arr));
//        System.out.print(Arrays.toString(new int[]{removeElement(new int[]{2, 2, 3, 3}, 3)}));
        int[] arr={1,2,3,4,5,6};
        int k=2;
        left_rotate(arr,k);
        System.out.println(Arrays.toString(arr));
    }
}
