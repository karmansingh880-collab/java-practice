package poki;

import java.util.Arrays;

public class sorting {
    public static void main(String[] args){

//        int [] nums={0,1,2};
//
//        int left=0;
//        int right=nums.length-1;
//
//
//            int mid=nums.length/2;
//
//
//        while(left<right){
//            if((nums[left]%2!=0) && (nums[right] %2==0)){
//                int temp=nums[left];
//                nums[left]=nums[right];
//                nums[right]=temp;
//                left++;
//                right--;
//
//            }
//
//                else if (nums[mid] % 2 == 0) {
//                    while (left >= 0) {
//                        if (nums[left] != 0) {
//                            int temp = nums[left];
//                            nums[left] = nums[right];
//                            nums[right] = temp;
//                            left--;
//                        }
//                    }
//                } else if (nums[mid] % 2 != 0) {
//                    while (right <= nums.length - 1) {
//                        if (nums[right] % 2 == 0) {
//                            int temp = nums[right];
//                            nums[right] = nums[left];
//                            nums[left] = temp;
//                            right++;
//                        }
//                    }
//                }
//
//
//
//            else{
//                left++;
//                right--;
//            }
//        }
//                System.out.print(Arrays.toString(nums));
//


//        for(int i=0;i<arr.length;i++){
//            boolean check=false;
//            for(int j=0;j<arr.length;j++){
//                if(j+1==arr.length){
//                    continue;
//                }
//                else if(arr[j+1]<arr[j]){
//                    int temp = arr[j];
//                    arr[j] = arr[j+1];
//                    arr[j+1] = temp;
//                    check=true;
//                }
//
//            }
//            if(!check){
//                break;
//            }
//
//        }
//        System.out.print(Arrays.toString(arr));


//        int[] heights={1,1,4,2,1,3};
//        int[] new_heights=heights.clone();
//
//
//        for(int i=0;i<heights.length;i++) {
//            boolean check = false;
//            for (int j = 0; j < heights.length; j++) {
//                if (j + 1 == heights.length) {
//                    continue;
//                } else if (heights[j] > heights[j + 1]) {
//                    int temp = heights[j];
//                    heights[j] = heights[j + 1];
//                    heights[j + 1] = temp;
//                    check=true;
//
//                }
//            }
//            if(!check){
//                break;
//            }
//
//        }
//        int count=0;
//        for(int i=0;i<heights.length;i++){
//             if(heights[i]!=new_heights[i]){
//                count++;
//            }
//        }
//        System.out.print(count);


int [] arr1={2,3,1,3,2,4,6,7,9,2,19};
int[] arr2={2,1,4,3,9,6};
int left=0;
Arrays.sort(arr1);
for(int i=0;i<arr2.length;i++){

    int right = arr1.length - 1;

    while (left < right) {
        if (arr1[right] == arr2[i]) {
            if (arr1[left] != arr1[i]) {

                int temp = arr1[right];
                arr1[right] = arr1[left];
                arr1[left] = temp;
                right--;
                left++;
            }
            else{
                if(arr1[left]!=arr1[right]){
                    int temp = arr1[right];
                    arr1[right] = arr1[left];
                    arr1[left] = temp;
                    right--;
                    left++;
                }
                else{
                    continue;
                }
            }

        } else if (arr1[left] == arr2[i]) {
            left++;

        }  else {
            right--;
        }

}


}
System.out.print(Arrays.toString(arr1));
















    }
}
