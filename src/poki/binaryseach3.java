package poki;

import java.util.Arrays;
import java.util.OptionalInt;

public class binaryseach3 {
    public static void main(String[] args){
//        int[] arr={2,4,1,3,5};
//        int sum=0;
//        int[] new_arr=new int[arr.length];
//        for(int i=0;i<arr.length;i++){
//
//            sum+=arr[i];
//            new_arr[i]=sum;
//        }
//        System.out.print((Arrays.toString(new_arr)));
//
//        int l=1;
//        int r=3;
//        if(l==0){
//            System.out.print(new_arr[r]);
//        }
//        else{
//            System.out.print(new_arr[r]-new_arr[l-1]);
//        }

//        int [] arr={1,1,1,0,1};
//        int target=0;
//
//        int l=0;
//        int h=arr.length-1;
//
//        while(l<=h) {
//            int m = l + (h - l) / 2;
//            if (arr[m] == target) {
//                System.out.print("TRUE");
//
//            }
//            if (arr[l] == arr[m] && arr[m] == arr[h]) {
//                l++;
//                h--;
//                continue;
//            } else if (arr[l] <= arr[m]) {
//                if (arr[l] <= target && target < arr[m]) {
//                    h = m - 1;
//                } else {
//                    l = m + 1;
//                }
//            } else {
//                if (arr[m] < target && target <= arr[h]) {
//                    l = m + 1;
//                } else {
//                    h = m - 1;
//                }
//            }
//        }
//        System.out.print("False");


int[] arr={3,6,7,11};
System.out.print(minEatingSpeed(arr,8));


}





    static int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = 0;
        for (int pile : piles) {
            high = Math.max(high, pile);
        }

        int ans = high;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            long total = 0;
            for (int pile : piles) {
                total += (long) Math.ceil((double) pile / mid);
            }

            if (total <= h) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return ans;
    }


}

