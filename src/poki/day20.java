package poki;

import java.util.*;

public class day20 {
    public static void main(String[] args) {
//        int [] arr={3,-2,5,1,-4};
//        int sum=0;
//        int [] new_arr=new int[arr.length];
//        for(int i=0;i<arr.length;i++){
//            sum+=arr[i];
//            new_arr[i]=sum;
//        }
//        System.out.print(Arrays.toString(new_arr));
//
//        int l=2;
//        int r=2;
//        if(l==0){
//            System.out.print(new_arr[r]);
//        }
//        else{
//            System.out.print(new_arr[r]-new_arr[l-1]);
//        }

//        int[] nums = {0, 0, 0, 0};
//        Arrays.sort(nums);
//
//        List<List<Integer>> res = new ArrayList<>();
//
//        int n=nums.length;
//        for (int i = 0; i < n - 2; i++) {
//                int j = i + 1, k = n - 1;
//
//                if (i > 0 && nums[i] == nums[i - 1]) continue;
//
//                while (j < k) {
//                    int sum = nums[i] + nums[j] + nums[k];
//                    if (sum == 0) {
//                        res.add(Arrays.asList(nums[i], nums[j], nums[k]));
//
//                        j++;
//                        k--;
//                        while (j < k && nums[j] == nums[j - 1]) j++;
//                    } else if (sum < 0) j++;
//                    else k--;
//
//                }
//            }
//        System.out.print(res);
//        int[] arr={-2, 1, -3, 4, -1, 2, 1, -5, 4};
//        int sum=0;
//        int m_sum=Integer.MIN_VALUE;
//        for(int i:arr){
//            sum+=i;
//            if (sum>m_sum){
//                m_sum=sum;
//            }
//            if (sum<0){
//                sum=0;
//            }
//        }
//        System.out.print(m_sum);



//        int[] arr={1,8,6,2,5,4,8,3,7};
//
//        int l=0;
//        int max_arr=0;
//        int r=arr.length-1;
//
//        while(l<r){
//            int area=Math.min(arr[l],arr[r])*(r-l);
//            if(area>max_arr){
//                max_arr=area;
//            }
//            if(arr[l]>arr[r]){
//                r--;
//            }else{
//                l++;
//            }
//        }
//        System.out.print(max_arr);

//        int[] arr={-1,0,1,2,-1,-4};
//        Arrays.sort(arr);
//        List<List>res=new ArrayList<>();
//        for(int i=0;i<arr.length-2;i++){
//            if (i > 0 && arr[i] == arr[i - 1]) continue;
//            int j=i+1 , k=arr.length-1;
//            while(j<k){
//                int sum=arr[i]+arr[j]+arr[k];
//                if(sum==0){
//                    res.add(Arrays.asList(arr[i],arr[j],arr[k]));
//                    while (j < k && arr[j] == arr[j + 1]) j++;
//                    while (j < k && arr[k] == arr[k - 1]) k--;
//                    j++;
//                    k--;
//
//                }
//                else if(sum>0){
//                    k--;
//                }else{
//                    j++;
//                }
//            }
//        }
//        System.out.print(res);

//                int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
//
//                int maxSum = Integer.MIN_VALUE;
//                int currentSum = 0;
//
//                int start = 0;
//                int maxStart = 0;
//                int maxEnd = 0;
//
//                for (int i = 0; i < arr.length; i++) {
//                    // If currentSum is 0, this is the start of a new potential subarray
//                    if (currentSum == 0) {
//                        start = i;
//                    }
//
//                    currentSum += arr[i];
//
//                    // Update max sum and save the indices
//                    if (currentSum > maxSum) {
//                        maxSum = currentSum;
//                        maxStart = start;
//                        maxEnd = i;
//                    }
//
//                    // If sum becomes negative, reset it to 0
//                    if (currentSum < 0) {
//                        currentSum = 0;
//                    }
//                }
//
//                System.out.println("Maximum Sum: " + maxSum);
//                System.out.println("Subarray Indices (Start, End): [" + maxStart + ", " + maxEnd + "]");

//                int[] nums={1,2,3,4};
//        int n = nums.length;
//        int[] ans = new int[n];
//
//        // ==========================================
//        // PASS 1: LEFT to RIGHT (Build Prefix Products)
//        // ans[i] = product of all elements to the LEFT of i
//        // ==========================================
//        int prefix = 1;
//        for (int i = 0; i < n; i++) {
//            ans[i] = prefix;
//            prefix *= nums[i];
//        }
//
//        int suffix = 1;
//        for (int i = n - 1; i >= 0; i--) {
//            ans[i] *= suffix;     // Combine Left (ans[i]) * Right (suffix)
//            suffix *= nums[i];
//        }
//                System.out.print(Arrays.toString(ans));

//        int[] arr = {3,-1,4};
//
//                int maxSum = Integer.MIN_VALUE;
//                int currentSum = 1;
//
//                int start = 0;
//                int maxStart = 0;
//                int maxEnd = 0;
//                int max = Arrays.stream(arr).max().getAsInt();
//
//                for (int i = 0; i < arr.length; i++) {
//                    // If currentSum is 0, this is the start of a new potential subarray
//                    if (currentSum == 1) {
//                        start = i;
//                    }
//
//                    currentSum *= arr[i];
//
//                    if (currentSum > maxSum) {
//                        maxSum = currentSum;
//                        maxStart = start;
//                        maxEnd = i;
//                    }
//
//                    // If sum becomes negative, reset it to 0
//                    if (currentSum <=arr[i]) {
//                        currentSum = 1;
//                    }
//                }
//
//                System.out.println("Maximum Sum: " + maxSum);
//                System.out.println("Subarray Indices (Start, End): [" + maxStart + ", " + maxEnd + "]");
//
//        class Solution {
//            public int maxProduct(int[] arr) {
//                int max = arr[0];
//                int min = arr[0];
//                int ans = arr[0];
//
//                for (int i = 1; i < arr.length; i++) {
//                    // If current element is negative, min and max swap roles!
//                    if (arr[i] < 0) {
//                        int temp = max;
//                        max = min;
//                        min = temp;
//                    }
//
//                    max = Math.max(arr[i], max * arr[i]);
//                    min = Math.min(arr[i], min * arr[i]);
//
//                    ans = Math.max(ans, max);
//                }
//
//                return ans;
//            }
//        }//take help in this


//int [] arr={2,2,1,1,1,2,2};
//
//        int candidate = 0, count = 0;
//        for (int num : arr) {
//            if (count==0){
//                candidate=num;
//            }
//             if(num==candidate){
//                count++;
//            }
//            else{
//                count--;
//            }
//        }
//        System.out.print(candidate);

//while(l<arr.length){
//    if(r==arr.length){
//        break;
//    }
//
//    else if(arr[l]==0){
//        if(arr[r]!=0){
//            int temp=arr[l];
//            arr[l]=arr[r];
//            arr[r]=temp;
//            l++;
//        }
//        r++;
//
//    }
//    else{
//        l++;
//        r++;
//    }
//}
//System.out.print(Arrays.toString(arr));
        int [] arr={2,3,-2,4};

        int max = arr[0];
                int min = arr[0];
                int ans = arr[0];

                for (int i = 1; i < arr.length; i++) {
                    // If current element is negative, min and max swap roles!
                    if (arr[i] < 0) {
                        int temp = max;
                        max = min;
                        min = temp;
                    }

                    max = Math.max(arr[i], max * arr[i]);
                    min = Math.min(arr[i], min * arr[i]);

                    ans = Math.max(ans, max);
                }
                System.out.print(ans);
//







        }
    }

