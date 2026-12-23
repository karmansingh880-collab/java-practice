package poki;
import java.util.*;

public class str11 {
    public static void main(String[] args) {
////        int [] arr={6, 2, 4, 2, 7, 6};
////        LinkedHashSet<Integer> map= new LinkedHashSet<>();
////        for( int i : arr){
////            if (map.contains(i)) {
////                System.out.println(i);
////            }
////            else{
////                map.add(i);
////            }
////        }
////        int[] arr={3, 8, 1, 9, 4, 7, 2};
////        int left=0;
////        int right=arr.length-1;
////        while(left<arr.length){
////            if (arr[left]+arr[right]==11){
////                System.out.println(arr[left]+":"+arr[right]);
////                right--;
////            }
////            else if (right==left){
////                right=arr.length-1;
////                left++;
////            }
////            else{
////                right--;
////            }
////        }
////        int max = 0;
////        int[] arr = {7, 2, 5, 1, 8, 3};
////        for (int i = 0; i < arr.length; i++) {
////                       for (int j = i; j < arr.length; j++) {
////                           int sum=0;
////                           int len=4;
////                           for(int k=i;k<=j;k++){
////                if (len == j - i + 1) {
////                    sum += arr[k];
////                }
////
////                    if (sum > max) {
////                        max = sum;
////                    }
////                }
////            }
////
////
////        }
////        System.out.println(max);
//
//
////        int max=0;
////        int sum=0;
////
////        for(int i=0;i<arr.length;i++){
////            if(i<4){
////                sum+=arr[i];
////                max=sum;
////            }
////            else if(4<arr.length){
////                sum=sum+arr[i]-arr[i-4];
////                if(sum>max){
////                    max=sum;
////                }
////            }
////        }
////
////
////        System.out.print(max);
//
////        String s="character";
////        char[] arr=s.toCharArray();
////        LinkedHashMap<Character,Integer> map=new LinkedHashMap<>();
////        for(char i:arr){
////            if(map.containsKey(i)){
////                map.put(i,map.get(i)+1);
////            }
////            else {
////                map.put(i,1);
////            }
////        }
////        for(char k:map.keySet()){
////            if(map.get(k)==1){
////                System.out.print(k);
////                break;
////            }
////        }
//        //        Deque<Integer> stack=new ArrayDeque<>();
//
////        int[] arr={7, 3, 5, 2, 6, 1};
////        int [] new_arr=new int[arr.length];
////        for(int i=0;i<arr.length;i++){
////            new_arr[i]=-1;
////
////            for(int j=i+1;j<arr.length;j++){
////                if(arr[i]<arr[j]){
////                    new_arr[i]=arr[j];
////                    break;
////                }
////            }
////        }
////        System.out.print(Arrays.toString(new_arr));
//
////        int[] arr={2, 1, 5, 6, 2, 3};
////        int left=0;
////        int right=arr.length-1;
////        while(left<arr.length){
////            if (arr[left]*arr[right]==10){
////                System.out.println(arr[left]+":"+arr[right]);
////                right--;
////            }
////            else if (right==left){
////                right=arr.length-1;
////                left++;
////            }
////            else{
////                right--;
////            }
////        }
////        String s="pwwkew";
////        char[] arr=s.toCharArray();
////        int maxLen = 0;
////
////        for (int left = 0; left < arr.length; left++) {
////
////            for (int right = left; right < arr.length; right++) {
////
////                boolean duplicate = false;
////
////                for (int k = left; k < right; k++) {
////                    if (arr[k] == arr[right]) {
////                        duplicate = true;
////                        break;
////                    }
////                }
////
////                if (duplicate) {
////                    break;
////                }
////
////                int len = right - left + 1;
////
////                if (len > maxLen) {
////                    maxLen = len;
////                }
////            }
////        }
////
////        System.out.println(maxLen);
//        String s = "listen";
//        String s1 = "silent";
//
//        char[] arr = s.toCharArray();
//        char[] arr1 = s1.toCharArray();
//
//        // Frequency of first string
//        HashMap<Character, Integer> map = new HashMap<>();
//
//        for (char a : arr) {
//            if (map.containsKey(a)) {
//                map.put(a, map.get(a) + 1);
//            } else {
//                map.put(a, 1);
//            }
//        }
//
//        // Frequency of second string
//        HashMap<Character, Integer> map1 = new HashMap<>();
//
//        for (char a1 : arr1) {
//            if (map1.containsKey(a1)) {
//                map1.put(a1, map1.get(a1) + 1);
//            } else {
//                map1.put(a1, 1);
//            }
//        }
//
//        // Combine by subtracting frequencies
//        HashMap<Character, Integer> combined = new HashMap<>();
//
//        for (char ch : map.keySet()) {
//            combined.put(ch, map.get(ch));
//        }
//
//        for (char ch : map1.keySet()) {
//            combined.put(
//                    ch,
//                    combined.getOrDefault(ch, 0) - map1.get(ch)
//            );
//        }
//
//        // Check whether all frequencies became 0
//        boolean anagram = true;
//
//        for (int value : combined.values()) {
//            if (value != 0) {
//                anagram = false;
//                break;
//            }
//        }
//
//        if (anagram) {
//            System.out.println("Anagram");
//        } else {
//            System.out.println("Not Anagram");
//        }




//String s="aaabbccccdde";
//char[] arr=s.toCharArray();
//HashMap<Character,Integer> map=new HashMap<>();
//for(char a:arr){
//    if(map.containsKey(a)){
//        map.put(a,map.get(a)+1);
//    }
//    else{
//        map.put(a,1);
//    }
//}
//for(char e:map.keySet()){
//    System.out.print(String.valueOf(e)+map.get(e));
//}


//        int x = 9 ^ 4 ^ 6 ^ 9 ^ 4;
//        System.out.println(x); is 6 as 9^9 and same as 4 will become 0
        int [] arr={5, 7, 3, 5, 9, 7, 2, 2};
        int xor = 0;

        for (int num : arr) {
            xor ^= num;
        }

        int bit = xor & -xor;

        int a = 0;
        int b = 0;

        for (int num : arr) {
            if ((num & bit) != 0) {
                a ^= num;
            } else {
                b ^= num;
            }
        }

        System.out.println(a);
        System.out.println(b);









          }
}
