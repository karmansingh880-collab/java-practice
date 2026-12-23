//package poki;
//import java.util.*;
//
//public class r1 {
//    public static void main(String[] args){
////        int[] arr={2,7,11,15};
////        int l=0;
////        int r=arr.length-1;
////
////        while(l<r){
////            if(arr[l]+arr[r]==9){
////                System.out.print(Arrays.toString(new int[]{arr[l], arr[r]}));
////            }
////            else if(arr[l]+arr[r]>9){
////                r--;
////            }
////            else {
////                l++;
////            }
////        }
//
//        int[] nums={-1,0,1,2,-1,-4};
//        Arrays.sort(nums);
//        List<List<Integer>>res=new ArrayList<>();
//        int n=nums.length;
//        for(int i=0;i<nums.length-2;i++){
//            if(nums[i]>0)break;
//            if(i>0 &&nums[i]==nums[i-1]) continue;
//            int l=i+1, r=n-1;
//            while(l<r){
//                int sum=nums[i]+nums[l]+nums[r];
//                if(sum==0){
//                    res.add(Arrays.asList(nums[i],nums[l], nums[r]));
//                    l++;r--;
//                    while(l<r&&nums[l]==nums[l-1])l++;
//                    while(l<r&&nums[r]==nums[r-1])r--;
//                }else if(sum<0){
//                    l++;
//                }
//                else{
//                    r--;
//                }
//            }
//        }
//        System.out.print(res);
////        int [] arr={1,8,6,2,5,4,8,3,7};
////        int l = 0,best=0;
////        int r=arr.length-1;
////        while(l<r){
////            int area = Math.min(arr[l], arr[r]) * (r - l);
////            best = Math.max(best, area);
////            if (arr[l] < arr[r]) l++;
////            else r--;
////        }
////        System.out.print(best);
////        int[] arr={1,1,1,2,2,3};
////        int l=0, r=0;
////        int m=0,count=0;
////        while(l<arr.length){
////            if(r==arr.length){
////                break;
////            }
////            if(l!=r){
////                if(arr[l]==arr[r] & count<2){
////                    arr[m]=arr[r];
////                    r++;count++;m++;
////                }
////                else if(arr[l]!=arr[r]){
////                    l=r;
////                    count=0;
////                    arr[m]=arr[l];
////                    m++;r++;count++;
////                }
////                else{
////                    r++;
////                }
////
////            }
////
////            else if(l==r){
////                arr[m]=arr[r];
////                count++;
////                m++;
////                r++;
////            }
////        }
////        System.out.print(Arrays.toString(arr));
////        class Solution {
////            public int lengthOfLongestSubstring(String s) {
////                char[] arr = s.toCharArray();
////                HashMap<Character,Integer> map=new HashMap<>();
////                int max_length=Integer.MIN_VALUE;
////                int left=0;
////                int right =0;
////                if(s.isEmpty()){
////                    return 0;
////                }
////                while(left<arr.length){
////                    if(right==arr.length){
////                        break;
////                    }
////                    if(left!=right){
////                        if(map.containsKey(arr[right])){
////                            int len=right-left;
////                            map.remove(arr[left]);
////                            left++;
////                            if(len>max_length){
////                                max_length=len;
////                            }
////
////
////                        }
////                        else{
////                            int len = right - left+1;
////                            if (len > max_length) {
////                                max_length = len;
////                            }
////                            map.put(arr[right],right);
////                            right++;
////                        }
////
////
////                    }
////                    else {
////                        map.put(arr[right],right);
////                        right++;
////                    }
////                }
////                if(arr.length==1){
////                    return 1;
////                }
////                return max_length;
////            }
//////        }
////        int [] arr={2,3,1,2,4,3};
////        int sum=0,l=0,r=0;
////        int target=7;
////        int min_length=Integer.MAX_VALUE;
////        for(int i=0;i<arr.length;i++){
////            sum+=arr[i];
////            r++;
////            while(sum>=target){
////                int len=r-l;
////                sum-=arr[l];
////                if(len<min_length){
////                    min_length=len;
////                }
////                l++;
////            }
////        }
////        if(min_length!=Integer.MAX_VALUE){
////            return min_length;
////        }
////        return 0;
//
////        class Solution {
////            public boolean checkInclusion(String s1, String s2) {
////
////                int n = s1.length();
////                int m = s2.length();
////
////                if (n > m) return false;
////
////                char[] arr = s1.toCharArray();
////                Arrays.sort(arr);
////
////                for (int i = 0; i <= m - n; i++) {
////
////                    char[] temp = s2.substring(i, i + n).toCharArray();
////
////                    Arrays.sort(temp);
////
////                    if (Arrays.equals(arr, temp)) {
////                        return true;
////                    }
////                }
////
////                return false;
////            }
////        }
////int [] arr={-1,-1,1};
////        int l=0;
////        int r=0;
////        int count=0;
////        int sum=0;
////        int k=0;
////        for (int j : arr) {
////            sum += j;
////            if(sum<0){
////
////            }
////            while(sum>=k){
////                if(sum==k){
////                    count++;
////                }
////                sum -= arr[l];
////
////                l++;
////                if(l==arr.length){
////                    break;
////                }
////            }
////        }
////        System.out.print(count);
//
////        int[] arr={1,1,1};
////int sum=0; int count=0, k=2;
////HashMap<Integer,Integer> map=new HashMap<>();
////        map.put(0,1);
////for(int i:arr){
////
////    sum+=i;
////
////        int diff=sum-k;
////        if(map.containsKey(diff)){
////            count+=map.get(sum-k);
////        }
////        map.put(sum,map.getOrDefault(sum,0)+1);
////
////
////}
////System.out.print(count);
//
////        int[] nums={1};
////int result=0;
////int l=0, target=1;
////int r=nums.length-1;
////        while(l<=r){
////            int m=l+(r-l)/2;
////            if(nums[m]==target){
////                if(nums[m-1]==target){
////                    System.out.print(new int[]{m-1,m});
////                }
////
////                else if(nums[m+1]==target){
////                    System.out.print(new int[]{m,m+1});
////                }
////                else {
////                    System.out.print(new int[]{m,-1});
////                }
////            }
////
////            else if(nums[m]<target){
////                l=m+1;
////            }
////            else{
////                r=m-1;
////            }
////        }
////        class Solution {
////            private int firstOcc(int[] nums, int target) {
////                int start = 0, end = nums.length - 1, ans = -1;
////
////                while (start <= end) {
////                    int mid = start + (end - start) / 2;
////
////                    if (nums[mid] > target) end = mid - 1;
////                    else if (nums[mid] < target) start = mid + 1;
////                    else {
////                        ans = mid;
////                        end = mid - 1;
////                    }
////                }
////
////                return ans;
////            }
////
////            private int lastOcc(int[] nums, int target) {
////                int start = 0, end = nums.length - 1, ans = -1;
////
////                while (start <= end) {
////                    int mid = start + (end - start) / 2;
////
////                    if (nums[mid] > target) end = mid - 1;
////                    else if (nums[mid] < target) start = mid + 1;
////                    else {
////                        ans = mid;
////                        start = mid + 1;
////                    }
////                }
////
////                return ans;
////            }
////
////            public int[] searchRange(int[] nums, int target) {
////                int first = firstOcc(nums, target);
////
////                if (first == -1) return new int[]{-1, -1};
////
////                return new int[]{first, lastOcc(nums, target)};
////            }
////        }
//
//
//
//
//    }
//}
