package poki;
import java.lang.String;

public class str1 {
    public static void main(String[] args){
        String s="madam";
        int count=0;
        char[] arr=s.toCharArray();
        for(char k:arr){
        System.out.println(k);
        count+=1;
    }
        int left=0;
        int right=arr.length-1;
        while (left<right){
            char temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;
        }
        String reversed = new String(arr);
        System.out.println(count);
        System.out.println(arr);
        if(reversed.equals(s)){
            System.out.print("palindrome");
        }
        else{
            System.out.print("not palindrome");

        }
    }


}
