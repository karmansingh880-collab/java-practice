package poki;
import java.util.HashMap;
import java.util.HashSet;

public class hash6 {
//    public static void main(String[] args){
//        int [] arr={2,7,11,46};
//        HashMap<Integer,Integer> map=new HashMap();
//        for(int num:arr){
//            if (map.containsKey(num)) {
//                map.put(num, map.get(num) + 1);
//            }
//            else {
//                map.put(num,1);
//            }
//            }
//        for(int key:map.keySet()){
//            int number=9-key;
//            if (map.containsKey(number)){
//                System.out.println(number+" and"+ key);
//                break;
//            }
//        }
//        int[] arr={3,2,3};
//        HashMap<Integer,Integer> map=new HashMap();
//        int mid_num=arr.length/2;
//        for(int num:arr){
//            if (map.containsKey(num)) {
//                map.put(num, map.get(num) + 1);
//            }
//            else {
//                map.put(num,1);
//            }
//        }
//        boolean majoirty=false;
//        for(int key:map.values()){
//            if (key>mid_num){
//                majoirty=true;
//                break;
//
//            }
//            else{
//                majoirty=true;
//            }
//        }
//        if(majoirty){
//            System.out.print("yes");
//        }
//        else{
//            System.out.print("no");
//        }
//
//        }
//    }

//    no i dont think freq counting will help in problem 3 in anagrm as this only use for to count how many times a value same occur not for index or location
//
//public static void dup(int[] arr) {
//    int[] new_arr = new int[arr.length - 1];
//    boolean dup = false;
//    for (int i = 0; i < arr.length - 1; i++) {
//        for (int j = 0; j < arr.length - 1; j++) {
//            if (i != j) {
//                if (arr[i] == arr[j]) {
//                    dup = true;
//                    break;
//                }
//
//            }
//        }
//    }
//    if(dup){
//        System.out.print("contains dup");
//    }
//    else {
//        System.out.print("no dup found");
//    }
//}
//
//
//    public static void main(String[] args) {
//        dup(new int[]{1, 2, 3});
//    }

    public static void main(String[] args) {
        int[] arr = {1,1, 2, 3};
        HashSet<Integer> map = new HashSet<>();
        for (int num : arr) {
            if (map.contains(num)) {
                System.out.print("duplicate");
            } else {
                map.add((num));
            }


        }
    }
}



