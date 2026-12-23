package poki;

import java.util.LinkedHashMap;

public class str13 {
    public static void main(String[] args){
//        1) i will use linkedhashmap to grt according to original array
//        2)

        int[] arr={4, 9, 2, 7, 5, 1, 8};
//        for(int i=0;i<arr.length-2;i++){
//            for(int j=1;j<arr.length-1;j++){
//                for(int k=2;k<arr.length;k++){
//                    if(arr[i]+arr[j]+arr[k]==10){
//                        System.out.println(arr[i]+":"+arr[j]+":"+arr[k]);
//                    }
//                }
//            }
//        }
        int left=0;
        int right=1;
        int k=2;
        while(left<arr.length-2){
            if(k<arr.length-1){
                if(k<arr.length){
                    if(arr[left]+arr[right]+arr[k]==10){
                          System.out.println(arr[left]+":"+arr[right]+":"+arr[k]);
                     }
                }
            }
        }
    }
}
