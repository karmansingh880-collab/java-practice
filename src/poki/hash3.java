package poki;
import java.util.Arrays;
import java.util.HashMap;

public class hash3 {
    public static void main(String[] args){
//        int[] arr={1,2,3,4,5};
//        int left=0;
//        int right=arr.length-1;
//        while(left<right){
//            int temp=arr[left];
//            arr[left]=arr[right];
//            arr[right]=temp;
//            left++;
//            right--;
//        }
//        System.out.print(Arrays.toString(arr));

//        int[] arr={0,2,0,5,4,0};
////        int left=0;
//        int[] new_arr=new int[arr.length-1];
//        int insert=0;
//        int right=0;
//        while (right< arr.length-1){
//            if(arr[right]!=0){
//                new_arr[insert]=arr[right];
//                insert++;
//                right++;
//            }
//            else{
//                right++;
//            }
//        }
//        System.out.print(Arrays.toString(new_arr));

//        int[] arr={7,1,3,4,5,6};
//        int minprice=arr[0];
//        int max_profit=0;
//
//
//        for(int i=0;i<arr.length;i++){
//            if(minprice>arr[i]){
//                minprice=arr[i];
//            }
//            int profit=arr[i]-minprice;
//            if(max_profit<profit){
//                max_profit=profit;
//            }
//        }
//        System.out.print(max_profit);
//      int[] nums = {2, 7, 11, 15};
//        int target = 9;
//       HashMap<Integer,Integer> map=new HashMap<>();
//        map.put(2,1);
//        map.put(7,2);
//        map.put(11,3);
//        map.put(15,4);

//        for (int i = 0; i < nums.length; i++){
//            int complement=target-nums[i];
//            if(map.containsKey(complement)){
//                System.out.println("Indices: " + map.get(complement) + " " + i);
//                break;
//            }
//
//            map.put(nums[i], i);
//            }

//        int[] arr={1,2,3,4,5};
//        int[] new_arr=new int[arr.length];
//        int insert=0;
//        int k=2;
//
//        for(int i=k;i<arr.length;i++){
//            new_arr[insert]=arr[i];
//            insert++;
//        }
//        for(int j=0;j<k;j++){
//            new_arr[insert]=arr[j];
//            insert++;
//        }
//        System.out.print(Arrays.toString(new_arr));

//        int[] arr={1,2,3,2,4,5,1};
//        int left=0;
//        int right=arr.length-1;
//        int[] new_arr=new int[arr.length];
//        int insert=0;
//        while(left<right){
//            if(arr[left]==arr[right]){
//                new_arr[insert]=arr[left];
//                left++;
//                insert++;
//            }
//            else{
//                right--;
//            }
//        }
//        System.out.print(new_arr[0]);

        int[] arr={2,3,4,5,6};
        int target=9;
        for(int i=0;i<arr.length-1;i++){
            for(int j=i+1;j<arr.length-1;j++){
                if(arr[i]+arr[j]==target){
                    System.out.print("indexes are"+i +"and" +j);
                }
            }
        }
        }
    }

