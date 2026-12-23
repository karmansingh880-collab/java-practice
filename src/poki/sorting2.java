package poki;









public class sorting2 {
    public static void main(String[] args){
        int[] arr = {3, 8, 2, 11, 5};
        int result=check(arr,0);
        System.out.print(result);
    }

    static int max_arr=Integer.MIN_VALUE;
    static int check(int[] arr,int i){

        if(i== arr.length-1){
            return (max_arr);
        }

        else{
            if(max_arr<arr[i]){
                max_arr=arr[i];
                i++;
                check(arr,i);
            }else {
                i++;
                check(arr, i);
            }
        }

        return 0;
    }

}
