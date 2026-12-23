package poki;

import java.util.*;

public class revision {
    public static void reverse(int[] arr, int left, int right) {
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }

    }

    public static void rotate(int[] arr, int k) {
        int n = arr.length;
        k = k % n;
        reverse(arr, 0, n - 1);
        reverse(arr, 0, k - 1);
        reverse(arr, k, n - 1);

    }

    public static void main(String[] args) {
//        int[] o={1,2,3,4,5};
//        int left =0;
//        int right=nums.length-1;
//        while (left<right){
//            int temp=nums[left];
//            nums[left]=nums[right];
//            nums[right]=temp;
//            left++;
//            right--;
//        }
//        System.out.print(Arrays.toString(nums));
//        int[] nums={0,2,0,9,0,3,4,5,5,0};
//        int r=0;
//        int[] o=new int[nums.length];
//        int insert=0;
//        while(r<nums.length){
//            if(nums[r]!=0){
//                o[insert]=nums[r];
//                r++;
//                insert++;
//            }
//            else{
//                r++;
//            }
//        }
//        System.out.print(Arrays.toString(o));

//        int[] arr = {3, 3, 2, 2};
////        int val = 3;
////        int insert=0;
////        for (int i = 0; i < arr.length; i++) {
////            if (arr[i] != val) {
////                arr[insert] = arr[i];
////                insert++;
////            }
////        }
////        System.out.print(insert);
//        int k=2;
//        rotate(arr,k);
//        System.out.print(Arrays.toString(arr));
//
//        int[] arr={1,2,30,4,5};
//        int sum=0;
//        int nu=0;
//        int[] prefix=new int[arr.length];
//        int insert=0;
//        while(nu<arr.length){
//            sum+=arr[nu];
//            prefix[insert]=sum;
//            nu++;
//            insert++;
//        }
//        System.out.print(Arrays.toString(prefix));
//        int l=0;
//        int r=2;
//        if(l==0){
//            System.out.println(prefix[r]);
//        }
//        else{
//            System.out.println(prefix[r]-prefix[l]);
//        }
//        int[] arr={1,2,3,4,5,66,6};
//        int k=3;
//        int sum=0;
//        int max=Integer.MIN_VALUE;
//        for(int i=0;i<k;i++){
//            sum+=arr[i];
//        }
//        max=sum;
//        for(int i=k;i<arr.length;i++){
//            sum=sum-arr[i-k]+arr[i];
//            if (sum>max){
//                max=sum;
//            }
//        }
//        System.out.println(max);

//        int[] arr={2, 3, -8, 7, -1, 2, 3};
//
//        int sum=0;
//        int max=Integer.MIN_VALUE;
//
//        for(int i=0;i<arr.length;i++){
//            sum+=arr[i];
//            if(sum<-1){
//                sum=0;
//            }
//            if (max<sum){
//                max=sum;
//            }
//        }
//        System.out.println(max);

//        int[] arr={1,2,3,4,1,2,3,4};
//
//        HashMap<Integer,Integer> map=new HashMap<>();
//        for(int i:arr){
//            if(map.containsKey(i)){
//                map.put(i,map.get(i)+1);
//            }
//            else{
//                map.put(i,1);
//            }
//        }
//        for(int num: map.keySet()){
//            System.out.println(num+":"+map.get(num));

//        }
//        String name="silent";
//        String name2="listen";
//
//        HashMap<Character,Integer> map=new HashMap<>();
//        char[] arr= name.toCharArray();
//        char[] arr1=name2.toCharArray();
//
//        for(char i:arr){
//            if(map.containsKey(i)){
//                map.put(i,map.get(i)+1);
//            }
//            else{
//                map.put(i,1);
//            }
//        }
//        for(char i:arr1){
//                if (!map.containsKey(i)) {
//                    System.out.println("Not Anagram");
//                    return;
//
//            }
//            else{
//                    map.put(i,map.get(i)-1);
//            }
//        }
//            for (Map.Entry<Character, Integer> entry : map.entrySet()) {
//
//                if (entry.getValue() != 0) {
//                    System.out.println("Not Anagram");
//                    return;
//                }
//            }
//
//            System.out.println("Anagram");
//        }

//        String s="silent";
//        char[] arr=s.toCharArray();

//        int left=0;
//        int right= arr.length-1;
//        while(left<right){
//            char temp=arr[left];
//            arr[left]=arr[right];
//            arr[right]=temp;
//            left++;
//            right--;
//
//        }
//        String new_s=new String(arr);
//        System.out.print(new_s);
//
//        for(int i=arr.length-1;i>=0;i--){
//            System.out.print(arr[i]);
//        }
//        String s="madam";
//        char[] arr=s.toCharArray();
//        for(int i=arr.length-1;i>=0;i--){
//            System.out.print(arr[i]);
//        }
//        System.out.println();
//        String new_s=new String(arr);
//        if (s.equals(new_s)){
//            System.out.println("palindrome");
//        }
//        else{
//            System.out.println("not palindrome");


//        }

//        String s = "jfwielhfuilang";
//        int count_v = 0;
//        int count_c = 0;
//        int count_space=0;
//        for (int i = 0; i < s.length(); i++) {
//
//                char arr = s.charAt(i);
//
//                if (arr == 'a' || arr == 'e' || arr == 'i' || arr == 'o' || arr == 'u') {
//                    count_v += 1;
//
//                } else if (arr == ' ') {
//                    count_space+=1;
//
//                } else {
//                    count_c += 1;
//                }

//        LinkedHashSet<Character> map=new LinkedHashSet<>();
//        char[] arr=s.toCharArray();
//        for(char num:arr){
//            map.add(num);
//
//        }
//        for(char i:map){
//            System.out.print(i);
//        }
//        LinkedHashMap<Character,Integer> map=new LinkedHashMap<>();
//        char[] arr= s.toCharArray();
//
//
//        for(char i:arr){
//            if(map.containsKey(i)){
//                map.put(i,map.get(i)+1);
//            }
//            else{
//                map.put(i,1);
//            }
//        }
//        for(char num: map.keySet()){
//            if(map.get(num)==1){
//                System.out.print("First non repeat: "+ num);
//                break;
//            }
//        }
        // i do trick here in hashset and hashmap i will also try logic one too so tomorrow these + ned more practice on entry set questions
//        int [] arr={1,2,3,4};
//        int[] new_arr=new int[arr.length];
//        int insert=0;
//
//        for(int i=0;i<arr.length;i++){
//            int prod=1;
//            for(int j=0;j<arr.length;j++){
//                if(i!=j){
//                    prod*=arr[j];
//
//                }
//            }new_arr[insert]=prod;
//            insert++;
//        }
//        System.out.print(Arrays.toString(new_arr));
//        int [] arr={16, 17, 4, 3, 5, 2};
//
//        int[] new_arr=new int[arr.length];
//        int insert=0;
//        int r=arr.length-1;
//        int leader=Integer.MIN_VALUE;
//
//        while(r>=0){
//            if(leader<arr[r]) {
//                leader=arr[r];
//                new_arr[insert]=arr[r];
//                r--;
//                insert++;
//            }
//            else{
//                r--;
//            }
//        }
//        System.out.print(Arrays.toString(new_arr));

//        int[] arr={1, 3, 5, 2, 2};
//        int left_sum=0;
//        int right_sum=0;
//        for(int i=0;i<arr.length;i++){
//            for(int o=0;o<i;o++){
//                left_sum+=arr[o];
//            }
//            for(int p=i;p<arr.length;p++){
//                right_sum+=0;
//            }
//            if(left_sum==right_sum){
//                System.out.print("equili is available");
//                break;
//            }
//            else{
//                System.out.print("no equili");
//            }
//        }
//        int[] arr={1,2,30,4,5};
//        int max=Integer.MIN_VALUE;
//        int sec_max=Integer.MIN_VALUE;
//        int third_max=Integer.MIN_VALUE;
//
//        for(int i=0;i<arr.length;i++){
//            if(max<arr[i]){
//                sec_max=max;
//                max=arr[i];
//            }
//            else if(sec_max<arr[i] && sec_max!=max){
//                third_max=sec_max;
//                sec_max=arr[i];
//            }
//            else if(third_max<arr[i] && third_max!=sec_max && third_max!=max){
//                third_max=arr[i];
//            }
//        }
//        System.out.print(third_max);
//        int [] arr={7,1,5,3,6,4};
//        int profit=0;
//        int max_profit=0;
//        int min_value=arr[0];
//        for(int i=0;i<arr.length;i++){
//            if(min_value>arr[i]){
//                min_value=arr[i];
//            }
//            profit=arr[i]-min_value;
//            if(max_profit<profit){
//                max_profit=profit;
//            }
//        }
//        System.out.print(max_profit);
            }
        }






