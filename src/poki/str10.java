package poki;
import java.util.*;

public class str10 {
    public static void main(String[] args) {
//        String s = "programming";
//
//        System.out.println(s.substring(3, 7));
//        System.out.println(s.indexOf('g'));
//        System.out.println(s.lastIndexOf('g'));
//        String s = "aabbccddeeffg";
//        HashSet<Character> map=new HashSet<>();
//        for(char a:s.toCharArray()){
//            if (map.add(a)) {
//                System.out.print(a);
//            }
//        }
//        String s = "1madam1";
//        char[] arr = s.toCharArray();
//        int left = 0;
//        int right = arr.length - 1;
//        while (left < right) {
//            char temp = arr[left];
//            arr[left] = arr[right];
//            arr[right] = temp;
//            left++;
//            right--;
//        }
//        String a = String.valueOf(arr);
//        if (s.equals(a)) {
//            System.out.print("palindrome");
//        }
//        else{
//            System.out.print("no");
//        }
//        String s="aca";
//        char[] arr=s.toCharArray();
//        int left=0;
//        int right=arr.length-1;
//        boolean ound=false;
//        while(left<right){
//            if(arr[left]==arr[right]){
//                ound=true;
//                left++;
//                right--;
//            }
//            else{
//                int l=left+1;
//                int r=right;
//                boolean skipleft = true;
//                while(l<r){
//                    if (arr[l] != arr[r]) {
//                        skipleft = false;
//                        break;
//                }
//                    l++;
//                    r--;
//            }
//                l = left;
//                r = right - 1;
//                boolean skipRight = true;
//
//                while (l < r) {
//                    if (arr[l] != arr[r]) {
//                        skipRight = false;
//                        break;
//                    }
//                    l++;
//                    r--;
//                }
//
//                ound = skipleft || skipRight;
//                break;
//        }
//        if(ound){
//            System.out.print("palindrome");
//        }
//        else{
//            System.out.print("no");
//        }
//            String s = "abca";
//            char[] arr = s.toCharArray();
//
//            int left = 0;
//            int right = arr.length - 1;
//            boolean found = true;
//
//            while (left < right) {
//
//                if (arr[left] == arr[right]) {
//                    left++;
//                    right--;
//                }
//                else {
//
//                    // Option 1: skip left
//                    int l = left + 1;
//                    int r = right;
//                    boolean skipLeft = true;
//
//                    while (l < r) {
//                        if (arr[l] != arr[r]) {
//                            skipLeft = false;
//                            break;
//                        }
//                        l++;
//                        r--;
//                    }
//
//                    // Option 2: skip right
//                    l = left;
//                    r = right - 1;
//                    boolean skipRight = true;
//
//                    while (l < r) {
//                        if (arr[l] != arr[r]) {
//                            skipRight = false;
//                            break;
//                        }
//                        l++;
//                        r--;
//                    }
//
//                    found = skipLeft || skipRight;
//                    break;
//                }
//            }
//
//            if (found) {
//                System.out.print("palindrome");
//            } else {
//                System.out.print("no");
//            }
//        String s="the sky is blue";
//        String[] words=s.split("\\s+");
//        for(int i=words.length-1;i>=0;i--){
//            System.out.print(words[i]+" ");
//        }

//        Deque<Character> stack=new ArrayDeque<>();
//        String s="hello";
//        for(char a:s.toCharArray()){
//            stack.add(a);
//        }
//        System.out.print(stack.reversed());

//        int[] arr={4,5,2,10,8};
//        Deque<Integer> stack=new ArrayDeque<>();
//            int[] new_arr=new int[arr.length-1];
//            int insert=0;
//        int top = -1;
//
//        for(int i:arr)
////
//        int[] arr = {4, 5, 2, 10, 8};
//
//        Deque<Integer> stack = new ArrayDeque<>();
//        int[] answer = new int[arr.length];
//
//        for (int i = arr.length - 1; i >= 0; i--) {
//
//            while (!stack.isEmpty() && stack.peek() <= arr[i]) {
//                stack.pop();
//            }
//
//            if (stack.isEmpty()) {
//                answer[i] = -1;
//            } else {
//                answer[i] = stack.peek();
//            }
//
//            stack.push(arr[i]);
//        }
//
//        System.out.println(Arrays.toString(answer));



//        Problem 1 — [Custom Diagnostic] ⭐⭐⭐
//        arr = [3, 1, 4, 1, 5, 9, 2] using linked hashmap and then will get the 3

//        arr = [2, 7, 11, 15, 3, 6]
//        target = 9
//
//        Find two elements whose sum is 9. for(int i=0;i<arr.length;i++){
//        for(int j=0;j<i;j++){
//        if arr[i]+arr[j]==9
//print

//        String s = "aabccbbad";
//char[] arr=s.toCharArray();
//int max_len=0;
//int len=0;
//int num=0;
//int left=0;
//int right=1;
//
//while(num<arr.length){
//    if(arr[left]==arr[right]){
//
//        for(int i=num;i<=left;i++){
//            len+=1;
//        }
//        if(max_len<len){
//            max_len=len-1;
//            len=0;
//        }
//        num=right-1;
//        left++;
//        right++;
//
//    }
//    else if(right==arr.length-1){
//        break;
//    }
//    else{
//        left++;
//        right++;
//    }
//}
//System.out.print(max_len);
//        String s = "aabccbbad";
//        char[] arr = s.toCharArray();
//
//        int maxLen = 0;
//
//        for (int left = 0; left < arr.length; left++) {
//
//            for (int right = left; right < arr.length; right++) {
//
//                boolean duplicate = false;
//
//                for (int k = left; k < right; k++) {
//                    if (arr[k] == arr[right]) {
//                        duplicate = true;
//                        break;
//                    }
//                }
//
//                if (duplicate) {
//                    break;
//                }
//
//                int len = right - left + 1;
//
//                if (len > maxLen) {
//                    maxLen = len;
//                }
//            }
//        }
//
//        System.out.println(maxLen);
    }
}
