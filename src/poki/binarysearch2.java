package poki;
import java.util.*;

public class binarysearch2 {
    public static void main(String[] args){
        int[] arr={1, 1, 1, 0, 1};

//        System.out.print(maxWindowSum(arr,2));
        System.out.print(sea(arr,0));
    }
//    static int maxWindowSum(int[] arr, int k){
//        int sum=0;
//        int max_sum=Integer.MIN_VALUE;
//        for (int i=0;i<k;i++){
//            sum+=arr[i];
//        }
//        if(sum>max_sum){
//            max_sum=sum;
//        }
//        for(int j=k;j<arr.length;j++){
//            sum=sum+arr[j]-arr[j-k];
//            if(sum>max_sum){
//                max_sum=sum;
//            }
//        }
//        return max_sum;
//    }
static int lowerBound(int[] arr, int target) {
    int low = 0, high = arr.length;
    while (low < high) {
        int mid = low + (high - low) / 2;
        if (arr[mid] >= target)
            high = mid;        // answer is mid or to the left
        else
            low = mid + 1;     // answer is to the right
    }
    return low;
}

    // First index where arr[i] is strictly-greater than target
    static int upperBound(int[] arr, int target) {
        int low = 0, high = arr.length;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] > target)
                high = mid;
            else
                low = mid + 1;
        }
        return low;
    }
//    static int peak(int[] arr, int k){
//        int l=0;
//        int h=arr.length-1;
//
//        while(l<=h){
//            int mid=l+(h-l)/2;
//            int missing=arr[mid]-(mid+1);
//
//            if(missing<k){
//                l=mid+1;
//            }else if(missing>=k){
//                h=mid-1;
//            }
//
//
//
//        }
//        return k+l;
//    }

    static int findMin(int[] arr,int target){
        int l=0;
        int h=arr.length-1;
        int min=Integer.MAX_VALUE;

        while(l<=h){
            int m=l+(h-l)/2;
            if(arr[m]==target){
                return m;
            }
            else if (arr[l] <= arr[m]) {
                if (arr[l] <= target && target < arr[m]) {
                    h = m - 1;
                } else {
                    l = m + 1;
                }
            } else {
                if (arr[m] < target && target <= arr[h]) {
                    l = m + 1;
                } else {
                    h = m - 1;
                }
            }


        }
        return -1;
    }
static boolean sea(int[]arr,int target){
    int l=0;
    int h=arr.length-1;
    int min=Integer.MAX_VALUE;

    while(l<=h){
        int m=l+(h-l)/2;
        if(arr[m]==target) {
            return true;
        }
        else if (arr[l] == arr[h] && arr[l] == arr[h]) {
                l++;
                h--;
                continue;
            }
        }
    return false;
}

}
