package poki;
import java.util.Arrays;

//public class hash4 {
//    public static void rotate(int[] arr, int k) {
//        int n = arr.length;
//        k = k % arr.length;
//
//        reverse(arr, 0, n - 1);
//        reverse(arr, 0, k - 1);
//        reverse(arr, k, n - 1);
//
//
//    }
//
//    public static void reverse(int[] arr, int left, int right) {
//        while (left < right) {
//            int temp = arr[left];
//            arr[left] = arr[right];
//            arr[right] = temp;
//
//            left++;
//            right--;
//        }
//    }
//
//
//    public static void main(String[] args) {
//        int[] arr = {1, 2, 3, 4, 5, 6, 7};
//        int k = 4;
//
//        rotate(arr, k);
//
//        System.out.println(Arrays.toString(arr));
//    }
//}


//public class hash4 {
//
//    public static void firstRepeat(int[] arr) {
//
//        for (int i = 0; i < arr.length; i++) {
//
//            for (int j = 0; j < i; j++) {
//
//                if (arr[i] == arr[j]) {
//                    System.out.println(arr[i]);
//                    return;
//                }
//            }
//        }
//
//        System.out.println("No repeating element");
//    }
//
//    public static void main(String[] args) {
//        firstRepeat(new int[]{1, 4, 3, 2, 2, 5, 1});
//    }
//}
import java.util.HashMap;

public class hash4{
    public static void frq(int[] arr){
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num:arr){
            if (map.containsKey(num)){
                map.put(num,map.get(num)+1);
            }
            else{
                map.put(num,1);
            }
        }
//        for(int key:map.keySet()){
//            System.out.println(key+":"+map.get(key));
//        }
//        int maxfreq=0;
//        int ans=-1;
//        for(int key: map.keySet()){
//            if(maxfreq<map.get(key)){
//                maxfreq=map.get(key);
//                ans=key;
//            }
//        }
//        System.out.println(ans+":"+maxfreq);


//        for(int key: map.keySet()){
//            if (map.get(key)==1){
//                System.out.print(key);
//                break;
//            }
//        }
        int target=9;
        for(int key: map.keySet()){
            int current_num=target-key;
            if (map.containsKey(current_num)){
                System.out.println(current_num+" and"+ key);
                break;
            }
        }


    }
//    public static void main(String[] args){
//        frq(new int[]{2,3,4,2,3,5,4});
//    }
public static void main(String[] args){
    frq(new int[]{2,7,11,15});
}
}
