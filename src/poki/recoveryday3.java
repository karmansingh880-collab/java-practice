package poki;
import java.util.*;

public class recoveryday3 {
    public static void main(String[] args){
//        int[] arr={1,2,3,4,5,6};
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

//        int[] arr={2, 1, 5, 1, 3, 2};
//        int k=3;
//        int sum=0;
//        int max=0;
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
//        System.out.print(max);

//        int[] arr={0, 1, 0, 0, 1, 1, 1, 0};
//
//        int max=Integer.MIN_VALUE;
//        int sum=0;
//        for(int i=0;i<arr.length;i++){
//            for(int j=i;j<arr.length;j++){
//                int count_one=0;
//                int count_zero=0;
//                for(int k=i;k<=j;k++){
//                    if (arr[k]==1){
//                        count_one++;
//                    }
//                    else if(arr[k]==0){
//                        count_zero++;
//                    }
//
//                }
//                if (count_one==count_zero){
//                    sum=count_zero+count_one;
//                    if(sum>max){
//                        max=sum;
//                    }
//
//                }
//            }
//        }
//        System.out.print(max);

//        int[] arr={3, 1, 4, 1, 5, 2, 6};

//        int[] arr={2, 1, 5, 1, 3, 2, 6};
//        int mx_length=0;
//        int answer=0;
//        for(int i=0;i<arr.length;i++){
//
//            for(int j=i;j<arr.length;j++){
////                int max=Integer.MIN_VALUE;
////                int min=Integer.MAX_VALUE;
////                min=arr[0];
//                HashMap<Integer,Integer> map=new HashMap<>();


//                for(int k=i;k<=j;k++){
//                    int num=arr[k];
//                    if(arr[k]>max){
//                        max=arr[k];
//                    }
//                    if(min>arr[k]){
//                        min=arr[k];
//                    }
//
//                }
//                if(max-min<=3) {
//                    int length =j -i + 1;
//                    if (mx_length<length) {
//                        mx_length=length;
//                    }
//                    map.put(num, map.getOrDefault(num, 0) + 1);
//                    for(int p: arr){
//                        if(map.containsKey((p))){
//                            map.put(p,map.get(p)+1);
//                        }
//                        else{
//                            map.put(p,1);
//                        }
//
//                        boolean valid = true;
//
//                        for (int p : map.keySet()) {
//                            if (map.get(p) > 2) {
//                                valid = false;
//                                break;
//                            }
//                            if (valid) {
//                                int length = j - i + 1;
//
//                                if (length > mx_length) {
//                                    mx_length = length;
//                                }
//                            }
//                        }
//                    }
//                }
//
//            }
//        }
//        System.out.print(answer+":"+mx_length);
//
//        String n="Java is powerfull language";
//        String[] words=n.split("\\s+");
//        for (int i = words.length - 1; i >= 0; i--) {
//            System.out.print(words[i] + " ");
//        }

//        String n="swiss";
//        HashMap<Character,Integer> map=new HashMap<>();
//        char[] origin=n.toCharArray();
//        for(char i:origin){
//            if(map.containsKey(i)){
//                map.put(i,map.get(i)+1);
//            }
//            else{
//                map.put(i,1);
//            }
//        }
//        for(char key:map.keySet()){
//            if(map.get(key)==1){
//                System.out.print(key);
//                break;
//            }
//        }


    }
}
