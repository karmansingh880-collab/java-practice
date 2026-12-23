package poki;

import java.util.Arrays;
import java.util.LinkedHashSet;

public class merge {
    public static void main(String [] args) {
//        int[] array = {10, 7, 8, 9, 1, 5};
////        mergesort(array, 0, array.length - 1);
//        quicksort(array, 0, array.length - 1);
//        for(int i=0;i<array.length;i++){
//            System.out.print(array[i]+" ");
//        }
//    }
//    private static void quicksort(int[] arr, int start, int end){
//        if(end<=start)return;
//        int pivot=partition(arr, start, end);
//        quicksort(arr,start,pivot-1);
//        quicksort(arr,pivot+1,end);
//    }
//    static void swap(int[] arr, int i, int j)
//    {
//        int temp = arr[i];
//        arr[i] = arr[j];
//        arr[j] = temp;
//    }
//    private static int partition(int[] arr, int start, int end){
//        int pivot=arr[end];
//        int i=start-1;
//        for (int j = start; j <= end - 1; j++) {
//            if (arr[j] < pivot) {
//                i++;
//                swap(arr, i, j);
//            }
//        }
//
//        // Move pivot after smaller elements and
//        // return its position
//        swap(arr, i + 1, end);
//        return i + 1;
//    }

//    private static void mergesort(int[] arr, int l, int r){
//        if(l<r){
//            int mid=(l+r)/2;
//            mergesort(arr,l,mid);
//            mergesort(arr,mid+1,r);
//
//            merge(arr,l, mid, r);
//        }
//
//    }
//    private static void merge(int[] arr, int l, int mid, int r) {
//
//        int[] temp = new int[r - l + 1];
//
//        int i = l;
//        int j = mid + 1;
//        int k = 0;
//
//        // Compare and merge both halves
//        while (i <= mid && j <= r) {
//
//            if (arr[i] <= arr[j]) {
//                temp[k] = arr[i];
//                i++;
//            } else {
//                temp[k] = arr[j];
//                j++;
//            }
//
//            k++;
//        }
//
//        // Copy remaining left-side elements
//        while (i <= mid) {
//            temp[k] = arr[i];
//            i++;
//            k++;
//        }
//
//        // Copy remaining right-side elements
//        while (j <= r) {
//            temp[k] = arr[j];
//            j++;
//            k++;
//        }
//
//        // Copy merged elements back into original array
//        for (int p = 0; p < temp.length; p++) {
//            arr[l + p] = temp[p];
//        }
//    }


//for(int i=0;i<arr.length;i++){
//    for(int j=0;j<arr.length;j++){
//        if(j+1==arr.length){
//            break;
//        }
//        else if(arr[j]>arr[j+1]){
//            int temp=arr[j];
//            arr[j]=arr[j+1];
//            arr[j+1]=temp;
//        }
//    }
//        for(int i=0;i<arr.length-1;i++){
//            int minindex=i;
//            for(int j=i+1;j<arr.length;j++){
//                if(arr[minindex]>arr[j]){
//                    minindex=j;
//
//                }
//
//            }
//            int temp=arr[i];
//            arr[i]=arr[minindex];
//            arr[minindex]=temp;
//
//
//}
//System.out.print(Arrays.toString(arr));
//        for (int i = 1; i < arr.length; ++i) {
//            int key = arr[i];
//            int j = i - 1;
//
//            // Move elements of arr[0..i-1] that are greater than key ahead
//            while (j >= 0 && arr[j] > key) {
//                arr[j + 1] = arr[j];
//                j = j - 1;
//            }
//            arr[j + 1] = key;
//        }
//        System.out.println(Arrays.toString(arr));


//        int [] nums={2,0,2,1,1,0};
//        int low=0;
//        int mid=0;
//        int high=nums.length-1;
//        while(mid<=high){
//            if(nums[mid]==0){
//                int temp=nums[low];
//                nums[low]=nums[mid];
//                nums[mid]=temp;
//                low++;
//                mid++;
//            }
//            else if(nums[mid]==1){
//                mid++;
//            }
//            else if(nums[mid]==2){
//                int temp=nums[mid];
//                nums[mid]=nums[high];
//                nums[high]=temp;
//                high--;
//            }
//        }
//        System.out.print(Arrays.toString(nums));


        int [] arr={1,1,2};
        for(int i=0;i<arr.length;i++){
            int minindex=i;
            for(int j=i+1;j<arr.length;j++){
                if (arr[minindex]>arr[j]){
                    minindex=j;
                }
            }
            int temp=arr[i];
            arr[i]=arr[minindex];
            arr[minindex]=temp;
        }

        LinkedHashSet <Integer> map=new LinkedHashSet<>();
        for(int i:arr){
            map.add(i);
        }
        System.out.print(map);
        int fst = Integer.MIN_VALUE;
        int sec = Integer.MIN_VALUE;
        int thd = Integer.MIN_VALUE;

        for (int x : map)
        {
            if (x > fst)
                fst = x;
        }

        for (int x : map)
        {
            if (x > sec && x!= fst)
                sec = x;
        }

        for (int x : map)
        {
            if (x > thd && x!= fst && x!= sec)
                thd = x;
        }
        if(map.size()>=3){
            System.out.print(thd);
        }
        else{
            System.out.print(fst);
        }

    }


















    }
