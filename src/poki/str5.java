//package poki;
//import java.util.*;
//
//public class str5 {
//    public static void main(String[] args) {
////        String s="programming";
////        HashMap<Character,Integer> map=new HashMap<>();
////        char[] arr=s.toCharArray();
////        for(char name:arr){
////            if(map.containsKey(name)){
////                map.put(name,map.get(name)+1);
////            }
////            else{
////                map.put(name,1);
////            }
////        }
////        for(char key:map.keySet()){
////            System.out.println(key+":"+map.get(key));
////        }
////        int[] arr={0, 1, 0, 3, 12, 0, 5};
////        int left=0;
////
////        int[] new_arr1=new int[arr.length];
////        int insert=0;
////        while(left < arr.length){
////            if(arr[left]!=0){
////                new_arr1[insert]=arr[left];
////                insert++;
////                left++;
////            }
////            else{
////                left++;
////            }
////        }
////        System.out.print(Arrays.toString(new_arr1));
//
////        int[] arr={4,2,7,1,8,3};
////        int max=0;
////
////        for(int i=0;i<arr.length;i++){
////            for(int j=i;j<arr.length;j++){
////                int sum=0;
////               for(int k=i;k<=j;k++){
////                   sum+=arr[k];
////                   if(max<sum){
////                       max=sum;
////                   }
////               }
////            }
////        }
////        System.out.print(max);
////        int[] arr = {4, 2, 7, 1, 8, 3};
////        int k = 3;
////        int max = 0;
////        int left = 0;
////        int sum = 0;
////        while (left < arr.length) {
////            if (left < k) {
////                sum += arr[left];
////                left++;
////            } else if (k < arr.length) {
////                sum = sum - arr[left - k] + arr[left];
////                left++;
////            }
////            if(max<sum){
////                max=sum;
////            }
////
////
////        }
////        System.out.print(max);
//
////        String s= "Java123@Code";
////        int upper = 0;
////        int lower = 0;
////        int digit = 0;
////        int special = 0;
////        for(int i=0;i<s.length();i++){
////            char ch=s.charAt(i);
////            if (Character.isLetter(ch)){
////                upper++;
////            } else if (Character.isLowerCase(ch)) {
////                lower++;
////            }
////            else if (Character.isDigit(ch)) {
////                digit++;
////            }
////            else {
////                special++;
////            }
//
//
////        }
////        String s="programming";
////        LinkedHashSet<Character>map=new LinkedHashSet<>();
////        for(int i=0;i<s.length();i++) {
////            char ch = s.charAt(i);
////            map.add(ch);
////        }
////        StringBuilder k = new StringBuilder();
////
////        for (char ch : map) {
////            k.append(ch);
////        }
////
////        System.out.print(k);
////        int [] arr={1, 3, 5, 8, 10, 12};
////        int left=0;
////        int right=arr.length-1;
////        while(left<right){
////            if(arr[right]-arr[left]==5){
////                System.out.print(arr[right] +"and"+arr[left]);
////                break;
////            }
////            else if(right==left+1){
////                left++;
////                right=arr.length-1;
////            }
////            else{
////                right--;
////            }
//
////        }
//
////
////        int[] arr = {1, 1, 2, 2, 3, 4, 4};
////
////        int left = 0;
////        int right = 1;
////        int insert = 1;
////
////        while (right < arr.length) {
////
////            if (arr[left] != arr[right]) {
////                arr[insert] = arr[right];
////                insert++;
////                left++;
////            }
////
////            right++;
////        }
////
////        System.out.println("Unique elements: " + insert);
////
////        for (int i = 0; i < insert; i++) {
////            System.out.print(arr[i] + " ");
////        }
//
////        int[] arr={2,2,1,1,1,2,2};
////        int num=arr.length/2;
////
////        HashMap<Integer,Integer> map=new HashMap<>();
////        for(int i: arr){
////            if (map.containsKey(i)){
////                map.put(i,map.get(i)+1);
////            }
////            else{
////                map.put(i,1);
////            }
////        }
////        for(int i:map.keySet()){
////            if(map.get(i)>num){
////                System.out.println(i+":"+map.get(i));
//            }
//        }
//    }
//
//}
