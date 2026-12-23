package poki;
import java.util.Arrays;


public class hash5 {
//    public static void main(String[] args){
//        int [] arr={2,7,4,11};
//        for(int i=0;i<arr.length;i++){
//            for(int j=0;j<i;j++){
//                if(arr[i]+arr[j]==9){
//                    System.out.println(arr[i]+" and "+arr[j]);
//                    break;
//                }
//            }
//        }
//    }
//}


    public  static void rotate(int[] arr, int k) {
        int n = arr.length;
        k = k % arr.length;
        reverse(arr, 0, n - 1);
        reverse(arr, 0, k - 1);
        reverse(arr, k, n - 1);
    }

    public static void reverse(int[] arr, int left, int right) {
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        int k = 4;

        rotate(arr, k);

        System.out.println(Arrays.toString(arr));
    }
}
