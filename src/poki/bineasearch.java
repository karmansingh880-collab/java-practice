//package poki;
//
//import java.util.Arrays;
//
//public class bineasearch {
//    public static void main(String[] args) {
////        int[] arr = {1, 0, 2, 1, 2, 1, 0};
////
////        int l=0;
////        int m=0;
////        int n=arr.length-1;
////
////        while(m<=n){
////            if(arr[m]==0){
////                int temp=arr[l];
////                arr[l]=arr[m];
////                arr[m]=temp;
////                l++;
////                m++;
////            }
////            else if(arr[m]==1){
////                m++;
////            }
////            else if(arr[m]==2){
////                int temp=arr[m];
////                arr[m]=arr[n];
////                arr[n]=temp;
////                n--;
////            }
////        }
////        System.out.print(Arrays.toString(arr));
//
////        int [] nums = {-1, 2, 1, -4};
////        int target = 1;
//
////        int[] arr = {0, 2, 5, 3, 1};
////        int target = 3;
////        System.out.println(peakIndexInMountainArray(arr));
//
//        int [] arr={2,3,4,7,11};
////        int k=5;
////        int mis=0;
////        int [] new_arr=new int [11];
////
////
////        int [] c_arr=new int[arr.length];
////        for (int i = 1; i <= 11; i++) {
////
////            boolean found = false;
////
////            for (int j = 0; j < arr.length; j++) {
////
////                if (arr[j] == i) {
////                    found = true;
////                    break;
////                }
////            }
////
////            if (!found) {
////                c_arr[mis]=i;
////                mis++;
////                if (mis == k) {
////                    System.out.print(i);
////                }
////            }
////        }
////
////
//        System.out.print(findKthPositive(arr,5));
//
//
//    }
//
////    static int binarySearch(int[] arr, int target) {
////        int hi = arr.length - 1;
////        int low = 0;
////        while (low<=hi) {
////
////            int mid = low + (hi - low) / 2;
////            if (arr[mid] == target) {
////                return mid;
////            } else if (arr[mid] < target) {
////                    low = mid + 1;
////                }
////            else if (arr[mid] > target) {
////                    hi = mid - 1;
////                }
////            else {
////                if ((low==hi) || (hi<low)){
////                    return low;
////                }
////            }
////            }
////        return low;
////        }
////static int mySqrt(int x){
////        int l=0;
////        int h=x;
////        while(l<=h) {
////            int mid = l + (h - l) / 2;
////            if ((long) mid * mid == x) {
////                return mid;
////
////            }
////            else if((long)mid*mid<x){
////                l=mid+1;
////            }
////            else if((long)mid*mid>x){
////                h=mid-1;
////            }
////        }
////        return h;
//
//
////   static int guessNumber(int n) {
////       int left = 1;
////       int right = n;
////       while (left <= right) {
////           int mid = (left + right) / 2;
////           int result = guess(mid);
////           if (result == 0) {
////               return mid;
////           } else if (result == -1) {
////               right = mid - 1;
////           } else if (result == 1) {
////               left = mid + 1;
////           }
////       }
////       return -1;
////   }
////   static int guess(int num){
////           int hidden = 6;
////           return Integer.compare(hidden, num);
////    }
//
////    static int binarysearch(int [] arr,int target){
////        int l=0;
////        int h=arr.length-1;
////        while(l<=h){
////            int m=l+(h-l)/2;
////            if(arr[m]==target){
////                return m;
////            }
////            else if(arr[m]<target){
////                l=m+1;
////            }
////            else if(arr[m]>target){
////                h=m-1;
////            }
////        }
////        return -1;
////    }
//static int lowerBound(int[] arr, int target){
//    int l=0;
//        int h=arr.length-1;
//        int answer=arr.length;
//        while(l<=h){
//            int m=l+(h-l)/2;
//            if(arr[m]<target){
//                l=m+1;
//            }
//            else{
//                answer=m;
//                h=m-1;
//            }
//        }
//        return answer;
//    }
////static int upperBound(int[] arr, int target){
////    int l=0;
////        int h=arr.length-1;
////        int answer=arr.length;
////        while(l<=h){
////            int m=l+(h-l)/2;
////            if(arr[m]<=target){
////                l=m+1;
////            }
////            else{
////                answer=m;
////                h=m-1;
////            }
////        }
////        return answer;
////
////}
//
//    /// /    static int countOccurrences(int[] arr, int target) {
//    /// /        int first = lowerBound(arr, target);
//    /// /        int afterLast = upperBound(arr, target);
//    /// /        return afterLast - first;
//    /// /    }
////    static int[] searchRange(int[] arr, int target) {
////        int first = lowerBound(arr, target);
////        int afterLast = upperBound(arr, target);
////        return new int[]{first,afterLast};
////    }
//
////static int singleNonDuplicate(int[] nums) {
////    int left = 0;
////    int right = nums.length-1;
////    while(left < right){
////        int mid = (left + right)/2;
////        if( (mid % 2 == 0 && nums[mid] == nums[mid +1]) || (mid %2 == 1 && nums[mid] == nums[mid - 1]) )
////            left = mid + 1;
////        else
////            right = mid;
////    }
////    return nums[left];
////}
////    static int peakIndexInMountainArray(int[] arr) {
////        int l = 0;
////        int h = arr.length - 1;
////        while (l < h) {
////            int m = l + (h-l) / 2;
////
////            if (arr[m] < arr[m + 1]) {
////                l = m + 1;
////            } else {
////                h=m;
////            }
////
////
////        }
////        return l;
////    }
////    static int findKthPositive(int[] arr, int k) {
////        int missingCount = 0;
////
////        for (int number = 1; ; number++) {
////            boolean found = false;
////
////            for (int value : arr) {
////                if (value == number) {
////                    found = true;
////                    break;
////                }
////            }
////
////            if (!found) {
////                missingCount++;
////                if (missingCount == k) {
////                    return number;
////                }
////            }
////        }
////    }
//
//
//}
//
//
//
