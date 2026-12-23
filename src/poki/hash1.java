package poki;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

//public class hash1 {
//    public static void main(String[] args) {
////        HashMap<Integer, Integer> map = new HashMap<>();
////        map.put(11,"tom");
////        map.put(1,"poki");
////
////        String s=map.get(110);
////        System.out.println(s);
////
////        System.out.println(map.containsKey(11));
////        Set<Integer> keys= map.keySet();
////        for(int i:keys){
////            System.out.println(map.get(i));
////        map.put(1, 1);
////        map.put(2, 2);
////        map.put(3, 2);
////        map.put(4, 3);
////        map.put(5, 3);
////        map.put(6, 3);
////        int count=0;
////        Set<Integer> keys = map.keySet();
////        for (int i : keys) {
////            if (map.containsKey(i)) {
////                map.get(i);
////                count++;
////            }
////            System.out.print(count);
//        int [] arr={1,2,2,3,3,3};
//        HashMap<Integer,Integer> map=new HashMap<>();
//        for(int num:arr){
//            if (map.containsKey(num)) {
//
//                map.put(num,map.get(num)+1);
//            }
//            else{
//                map.put(num,1);
//            }
//
//        }
//        for(int key:map.keySet()){
//            System.out.println(key+":"+map.get(key));
//        }
//        }
//
public class hash1 {
    public static void main(String[] args) {
        int[] arr = {1,2,3,2,4,5};
//        HashMap<Integer, Integer> map = new HashMap<>();
//        map.put("orange",20);
//        map.put("apple",22);
//        map.put("banana",25);
//
////        System.out.println(map);
//        for(String k:map.keySet()){
//            System.out.println(k+ ":"+ map.get(k));
//        for (int num : arr) {
//            if (map.containsKey(num)) {
//                map.put(num, map.get(num) + 1);
//            }
//            else{
//                map.put(num,1);
//            }
//        }
//        int non_repeat=Integer.MAX_VALUE;
//        int answer=0;
//        for(int num : arr){
//            if(map.get(num) == 1){
//                System.out.println(num);
//                break;
//            }
//        }

        HashSet<Integer> set=new HashSet<>();
        for(int num: arr){
            if (set.contains(num)){
                System.out.println(num+"-->duplicate found");
            }
            else{
                set.add(num);
            }
        }
        System.out.println(set);

        }
    }
