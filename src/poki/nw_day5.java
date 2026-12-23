package poki;
import java.util.*;

public class nw_day5 {
    public static void main(String[] args){
        int [] arr={1,2,1,3,2,5};
        int result=0;
        for (int i=0;i<arr.length;i++){
            result^=arr[i];
        }
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<arr.length;i++) {
            if (map.containsKey(arr[i])) {
                map.put(arr[i], map.get(arr[i]) + 1);
            } else {
                map.put(arr[i], 1);
            }
        }
        System.out.println(map);

            for(int j:map.keySet()){
                if(map.get(arr[j])==1){
                    System.out.println(result^arr[j]);
                }
            }

    }
}
