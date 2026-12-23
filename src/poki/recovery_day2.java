package poki;

import java.util.*;

public class recovery_day2 {
    public static void main(String[] args) {
//        int[] arr = {3, 1, 4, 2, 5};
//        int[] new_arr=new int[arr.length];
//        int insert=0;
//        int maxLength = 0;
//        for(int i=0;i<arr.length;i++){
//            for(int j=i;j<arr.length;j++){
//                int sum=0;
//                for(int k=i;k<=j;k++){
//                    sum+=arr[k];
//
//                    }
//                if (sum<=7){
//                    int length = j - i + 1;
//                    if (length > maxLength) {
//                        maxLength = length;
//                    }
//                }
//            }
//        }
//        System.out.println(maxLength);

//        int[] arr={4, -2, 3, -5, 2};
//        int min_sum=arr[0];
//        for(int i=0;i<arr.length;i++){
//            for(int j=i;j<arr.length;j++){
//                int sum=0;
//                for(int k=i;k<=j;k++){
//
//                    sum+=arr[k];
//                    if(sum<min_sum){
//                        min_sum=sum;
//                    }
//                }
//            }
//        }
//        System.out.println(min_sum);


//        int [] arr={2, 3, 1, 4, 2, 1};
//        int max_lenght=Integer.MIN_VALUE;
//        for(int i=0;i<arr.length;i++){
//            for(int j=i;j<arr.length;j++){
//                int sum=0;
//                for(int k=i;k<=j;k++){
//                    sum+=arr[k];
//                }
//                if(sum<=10){
//                    int length=j-i+1;
//                    if(length>max_lenght){
//                        max_lenght=length;
//                    }
//                }
//            }
//        }
//         System.out.println(max_lenght);

//        int[] arr = {2, 1, 2, 3, 1, 2};
//        int maxLength = 0;
//
//        for (int i = 0; i < arr.length; i++) {
//            for (int j = i; j < arr.length; j++) {
//                HashSet<Integer> map = new HashSet<>();
//
//                for (int k = i; k <= j; k++) {
//                    map.add(arr[k]);
//                    }
//                if (map.size() <= 2) {
//                    int length = j - i + 1;
//
//                    if (length > maxLength) {
//                        maxLength = length;
//                    }
//
//
//                }
//
//        }
//        System.out.print(maxLength);

//        int[] arr={4,2,7,2,4,9};
//        int answer=-1;
//        LinkedHashMap<Integer,Integer> map=new LinkedHashMap<>();
//        for(int num:arr){
//            if(map.containsKey(num)){
//                map.put(num,map.get(num)+1);
//            }
//            else{
//                map.put(num,1);
//            }
//
//        }
//        for(int key:map.keySet()){
//            if(map.get(key)<=2){
//                answer=key;
//                break;
//            }
//        }
//        System.out.print(answer);

//        int[] arr={0,1,0,3,12};
//        int val=0;
//        int insert=0;
//        int[] new_arr=new int[arr.length];
//        while(val<arr.length){
//            if(arr[val]!=0){
//                new_arr[insert]=arr[val];
//                insert++;
//            }
//            val++;
//        }
//        System.out.print(Arrays.toString(new_arr));
//        int []arr={1,2,3,445,5,6450};
//        int[] new_arr=new int[arr.length+1];
//        int val=222;
//        int index=arr.length;
//        int insert=2;
//
//        for(int i=arr.length-1;i>=insert-1;i--){
//            new_arr[index]=arr[i];
//            index--;
//
//        }
//        for(int i=insert-1;i>=0;i--){
//            new_arr[index]=arr[i];
//            index--;
//        }
//        new_arr[insert]=val;
//
//        System.out.print(Arrays.toString(new_arr));
    }
}
