package poki;
import java.util.*;

public class recovery_day {
    public static void reverse(int [] arr, int left, int right){
        while(left<right){
            int temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;
        }
    }
    public static void right_rotate(int[] arr, int k){
        int n=arr.length;
        k%=n;
        reverse(arr,0,n-1);
        reverse(arr,0,k-1);
        reverse(arr,k,n-1);
    }
    public static void left_rotate(int[] arr, int k){
        int n=arr.length;
        k%=n;
        reverse(arr,0,n-1);
        reverse(arr,0,n-k-1);
        reverse(arr,n-k,n-1);
    }

    public static int[] move_zero(int[] arr){
        int[] new_arr= new int[arr.length];
        int insert=0;
        int num=0;
        while(num<arr.length){
            if(arr[num]!=0){
                new_arr[insert]=arr[num];
                insert++;
                num++;
            }
            else{
                num++;
            }
        }
        return new_arr;
    }

    public static  int remove_element(int[] arr,int k){
        int insert=0;
        for(int i=0;i<arr.length;i++) {
            if (arr[i] != k) {
                arr[insert] = arr[i];
            }
        }
        return insert;
    }

    public static String highest_frequency(int[] arr){
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i:arr){
            if(map.containsKey(i)){
                map.put(i,map.get(i)+1);
            }
            else{
                map.put(i,1);
            }
        }
        int key=Integer.MIN_VALUE;
        int answer=-1;
        for(int k:map.keySet()){
            if(map.get(k)>key){
                key=map.get(k);
                answer=k;
            }
        }
        return "the highest_freq are "+answer+":"+key;
    }

    public static int[] products_except_self(int[] arr) {

        int n = arr.length;

        int[] left = new int[n];
        int[] right = new int[n];
        int[] ans = new int[n];

        // Left products
        left[0] = 1;
        for (int i = 1; i < n; i++) {
            left[i] = left[i - 1] * arr[i - 1];
        }

        // Right products
        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            right[i] = right[i + 1] * arr[i + 1];
        }

        // Final answer
        for (int i = 0; i < n; i++) {
            ans[i] = left[i] * right[i];
        }

        return ans;
    }

    public static void main(String[] args){

//        System.out.print(highest_frequency(new int[]{1, 1, 2, 2, 2}));
        System.out.print(Arrays.toString(products_except_self(new int[]{1, 2, 3, 4})));






    }}
