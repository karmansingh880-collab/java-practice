package poki;
import java.util.*;

public class str9 {
    public static void main(String[] args) {
//        int[] arr={4,2,4,7,2,4,9};
//        int answer=-1;
//        int max=0;
//        HashMap<Integer,Integer> map=new HashMap<>();
//        for(int i:arr){
//            if(map.containsKey(i)){
//                map.put(i,map.get(i)+1);
//            }
//            else{
//                map.put(i,1);
//            }
//
//        }
//        for(int k:map.keySet()){
//            if(map.get(k)>max){
//                max=map.get(k);
//                answer=k;
//            }
//        }
//        System.out.print(answer+":"+max);
//
//        int[] arr={1,2,3,4,6,8,10};
//        int left=0;
//        int right=arr.length-1;
//        while(left<arr.length){
//
//            if(arr[left]+arr[right]==12){
//                System.out.println("values are: "+arr[left] +"and"+ arr[right]);
//                left++;
//                right--;
//            }
//
//            else if(right==0){
//                left++;
//                right=arr.length-1;
//            }
//            else{
//                right--;
//            }
//        }
//        int[] arr={2, 1, 5, 1, 3, 2};
//        int sum=0;
//        int max=0;
//        int k=3;
//        for(int i=0;i<arr.length;i++){
//            if (i<k){
//                sum+=arr[i];
//                max=sum;
//            }
//            else if(k<arr.length){
//                sum=sum-arr[i-k]+arr[i];
//                if(sum>max){
//                    max=sum;
//                }
//            }
//        }
//        System.out.print(max);
//        String s = "swiss";
//        HashMap<Character, Integer> map = new HashMap<>();
//        for (char i : s.toCharArray()) {
//            if (map.containsKey(i)) {
//                map.put(i, map.get(i) + 1);
//            } else {
//                map.put(i, 1);
//            }
//
//        }
//        for (char k : map.keySet()) {
//
//            if (map.get(k) == 1) {
//                System.out.print(k);
//                break;
//            }

//        }
//        int[] arr={10, 5, 7, 10, 5};
//        int result=0;
//        for(int i=0;i<arr.length;i++){
//            result^=arr[i];
//        }
//        System.out.print(result);

//        int [] arr={3, 8, 2, 7, 4, 6};
//        int left=0;
//        int right=arr.length-1;
//        int closestDiff = Integer.MAX_VALUE;
//        int answerLeft = 0;
//        int answerRight = 0
//
//        while(left<arr.length){
//            int product=arr[left]*arr[right];
//            int diff = Math.abs(product - 20);
//            if(diff<closestDiff){
//                closestDiff=diff;
//                left++;
//                right--;
//            }
//
//            else if(right==0){
//                left++;
//                right=arr.length-1;
//            }
//            else{
//                right--;
//            } take help on this one
//        int[] arr = {3, 8, 2, 7, 4, 6};
//
//        int left = 0;
//        int right = arr.length - 1;
//
//        int closestDiff = Integer.MAX_VALUE;
//        int answerLeft = 0;
//        int answerRight = 0;
//
//        while (left < arr.length) {
//
//            int product = arr[left] * arr[right];
//            int diff = Math.abs(product - 20);
//
//            if (diff < closestDiff) {
//                closestDiff = diff;
//                answerLeft = arr[left];
//                answerRight = arr[right];
//            }
//
//            if (right == left + 1) {
//                left++;
//                right = arr.length - 1;
//            }
//            else {
//                right--;
//            }
//        }
//
//        System.out.println("Values are: " + answerLeft + " and " + answerRight);
//
//        int[] arr = {2, 7, 11, 3, 5, 4};
//        int target = 10;
//                for(int i=0;i<arr.length-2;i++){
//                    for(int j=i+1;j<arr.length-1;j++){
//
//                        for(int k=i+2;k<arr.length;k++){
//                         if(arr[i]+arr[j]+arr[k]==10){
//                             System.out.println(arr[i]+" "+arr[j]+" "+arr[k]);
//                            }
//                        }
//                    }
//        int[] arr = {2, 1, 11, 3, 5, 4};
//        int left=0;
//        int right=1;
//        int third=2;
//        while(left<arr.length-2){
//            if(arr[left]+arr[right]+arr[third]==10){
//                System.out.println(arr[left]+" "+arr[right]+" "+arr[third]);
//
//            }
//            else if(third<arr.length-1){
//                third=2;
//                right++;
//            }
//            else if(right<arr.length-2){
//                right=1;
//            }
//            else if((right<arr.length-2)&&(third<arr.length-1)){
//                left++;
//            }
//            else{
//                third++;
//            }
//        }
        int[] arr = {2, 1, 11, 3, 5, 4};

        int left = 0;
        int right = 1;
        int third = 2;

        while (left < arr.length - 2) {

            if (arr[left] + arr[right] + arr[third] == 10) {
                System.out.println(arr[left] + " " + arr[right] + " " + arr[third]);
            }

            // Move third
            if (third < arr.length - 1) {
                third++;
            }

            // third reached the end
            else if (right < arr.length - 2) {
                right++;
                third = right + 1;
            }

            // right reached the end
            else {
                left++;
                right = left + 1;
                third = right + 1;
            }
            }
        }




}