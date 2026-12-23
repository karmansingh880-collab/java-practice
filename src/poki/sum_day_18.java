package poki;
import java.util.*;

public class sum_day_18 {
    public static void main(String[] args){
//        int[] arr={-4, -1, -1, 0, 1, 2};
//        Arrays.sort(arr);
//        List<List<Integer>> result= new ArrayList<>();
//
//        for(int i=0;i<arr.length;i++){
//            if(i>0 && arr[i]==arr[i-1]){
//                continue;
//            }
//            int l=i+1;
//            int r=arr.length-1;
//
//            while(l<r){
//                int sum=arr[i]+arr[l]+arr[r];
//                if(sum<0){
//                    l++;
//                }else if(sum>0){
//                    r--;
//                }
//                else{
//
//                }
//            }
//        }
int [] height={1,1};
int left=0;
int max_ar=0;
        int right=height.length-1;
        while(left<right){
            int ar = Math.min(height[left], height[right]);
            int wid=(right - left);
            int area=ar*wid;
            if(area>max_ar){
                max_ar=area;
            }
            if(height[left]<height[right]) {
                left++;
            }else {
                right--;
            }
        }
        System.out.print(max_ar);


    }

}
