//package poki;
//import java.util.*;
//
////class Solution {
////    public int firstUniqChar(String s) {
////
////        char[] arr = s.toCharArray();
////
////        int left = 0;
////        int right = 0;
////
////        while (left < arr.length) {
////
////            if (right == arr.length) {
////                return left;
////            }
////
////            if (left != right && arr[left] == arr[right]) {
////                left++;
////                right = 0;
////            }
////            else {
////                right++;
////            }
////        }
////
////        return -1;
////    }
////}
//
////class Solution {
////    public String longestCommonPrefix(String[] arr) {
////        Arrays.sort(arr);
////        char[] first=arr[0].toCharArray();
////        char[] last=arr[arr.length-1].toCharArray();
////
////        if(arr[0].isEmpty()){
////            return  "";
////        }
////        String o="";
////        for(int i=0;i<first.length;i++){
////            if(first[i]==last[i]){
////                String s= String.valueOf(first[i]);
////                o+=s;
////            }
////            else{
////                break;
////            }
////        }
////        return o;
////    }
////}
////class Solution {
////    public boolean isAnagram(String s, String t) {
////
////        char[] arr=s.toCharArray();
////        char[] arr2=t.toCharArray();
////
////
////        boolean check=false;
////        if (s.length() != t.length()) {
////            return false;
////        }
////        Arrays.sort(arr);
////        Arrays.sort(arr2);
////
////
////        for(int i=0;i<arr.length;i++){
////            if(arr[i]==arr2[i]){
////                check=true;
////            }
////            else{
////                check=false;
////                break;
////            }
////        }
////        if(check){
////            return true;
////        }
////        return false;
////    }
////}
//
//public class nw_day3 {
//    public static void main(String[] args) {
////        String s="I LOVE JAVA";
////        String[] arr=s.split(" ");
////        int left=0;
////        int right=arr.length-1;
////        while(left<right){
////            String temp=arr[left];
////            arr[left]=arr[right];
////            arr[right]=temp;
////            left++;
////            right--;
////        }
////        System.out.print(Arrays.toString(arr));
//
////        String[] arr={"ab","a"};
////        Arrays.sort(arr);
//////        System.out.print(Arrays.toString(arr));
////        char[] first=arr[0].toCharArray();
////        char[] last=arr[arr.length-1].toCharArray();
////
//////        if (arr[0].isEmpty()){
//////            return "";
//////        }
////        String o=" ";
////        for(int i=0;i<first.length;i++){
////            if(first[i]==last[i]){
////                String s= String.valueOf(first[i]);
////                o+=s;
////            }
////
////            else{
////                break;
////            }
////        }
////        System.out.print(o);
//
//
//
//        String s = "add";
//        String k = "dad";
//        HashMap<Character, Character> map1 = new HashMap<>();
//        HashMap<Character, Character> map2 = new HashMap<>();
//
//
//        if (s.length() != k.length()) {
//            System.out.print("false");
//        }
//
//        boolean check=false;
//        for (int i = 0; i < s.length(); i++) {
//            char a = s.charAt(i);
//            char b = s.charAt(i);
//
//            if (map1.containsKey(a)) {
//                if (map1.get(a) != b) {
//                    check=true;
//                    break;
//                }
//            }else {
//                    map1.put(a, b);
//                }
//
//                if (map2.containsKey(b)) {
//                    if (map2.get(b) != a) {
//                        check=true;
//                        break;
//                    }
//                }else {
//                        map2.put(b, a);
//                    }
//                }
//        if(!check) {
//            System.out.print("iso");
//        }
//        else {
//            System.out.print("not iso");
//        }
//
//        String s="anagram";
//        String k="nagaram";
//
//
//        char[] arr=s.toCharArray();
//        char[] arr2=k.toCharArray();
//
//        HashMap<Character,Integer> map=new HashMap<>();
//        HashMap<Character,Integer> map2=new HashMap<>();
//        if (s.length() != k.length()) {
//            System.out.print("false");
//            return;
//        }
//
//        for(char o:arr){
//            if(map.containsKey(o)){
//                map.put(o,map.get(o)+1);
//            }
//            else{
//                map.put(o,1);
//            }
//        }
//        for(char l:arr2){
//            if(map2.containsKey(l)){
//                map2.put(l,map.get(l)+1);
//            }
//            else{
//                map2.put(l,1);
//            }
//        }
//
//        boolean check = true;
//
//        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
//
//            if (!map2.containsKey(entry.getKey()) ||
//                    !map2.get(entry.getKey()).equals(entry.getValue())) {
//
//                check = false;
//                break;
//            }
//        }
//
//        System.out.println(check);
//
//
////        String s="madam";
////        char[] arr=s.toCharArray();
////        char[] new_arr= new char[arr.length];
////
////        int left=0;
////        int right=arr.length-1;
////
////        while(left>=right){
////            char temp=arr[left];
////            new_arr[left]=arr[right];
////            new_arr[right]=temp;
////            left++;
////            right--;
////        }
////
////        boolean check=false;
////        for(int i=0;i<arr.length;i++){
////            if(arr[i]!=new_arr[i]){
////                check=true;
////                break;
////            }
////
////        }
////        if(!check){
////            System.out.print("palindrome");
////        }
////        else{
////            System.out.print("not palindrome");
////        }
////
////
//
//
//
//
//
//
//
//
//
//
//            }
//
//
//        }
//
