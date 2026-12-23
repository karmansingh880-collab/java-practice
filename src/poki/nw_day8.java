package poki;
import java.util.*;

//boolean ispalindrome(String s){ String s1=s.toLowerCase().replaceAll(" ","").replaceAll("[^a-z0-9]","");
//    char[] arr=s1.toCharArray();
//    int left=0;
//    int right=arr.length-1;
//
//    while(left<right){
//        char temp=arr[left];
//        arr[left]=arr[right];
//        arr[right]=temp;
//        left++;
//        right--;
//    }
//
//    String s2=new String(arr);
//
//    if(s1.equals(s2)){
//        return true;
//    }
//    return false;
//
//}

public class nw_day8 {
    public static void main(String [] args) {
//        String s1="aba";
//        String s2="baodbacoo";
//
//        char[] arr=s2.toCharArray();
//        String sum="";
//        for(int i=0;i<s1.length();i++){
//            sum+=arr[i];
//        }
//        for(int i=s1.length();i<arr.length;i++){
//            sum = sum.substring(i) + arr[i];
//        }
//        char[] arr1=s1.toCharArray();
//        Arrays.sort(arr1);
//        char[] arr2=sum.toCharArray();
//        Arrays.sort(arr2);
//
//        String n1= new String(arr1);
//        String n2=new String(arr2);
//        if(n1.equals(n2)){
//            System.out.print("true");
//        }
//        else{
//            System.out.print("fasle");
//        }
//        System.out.print(arr1);
//        n1.so
//        if(sum.equals(s1)) {
//            System.out.print(sum);
//
//        }
//        else{
//            System.out.print("nothing");
//
//        }

//String s1="  Bob    Loves  Alice   ";
//String s2=s1.trim();
//        String s=s2.replace("  "," ");
//
//String [] arr=s.split(" ");
//String sum="";
//for(int i=arr.length-1;i>=0;i--){
//    if(arr[i]!=" "){
//        sum+=arr[i];
//    }
//
//}
//System.out.print(Arrays.toString(arr));
//System.out.println();
//System.out.print(sum);
//        System.out.println();
//System.out.print(s2);


//        String s="A man, a plan, a canal: Panama";
//        String s1=s.toLowerCase().replaceAll(" ","").replaceAll("[^a-z0-9]","");
//        char[] arr=s1.toCharArray();
//        int left=0;
//        int right=arr.length-1;
//
//        while(left<right){
//            char temp=arr[left];
//            arr[left]=arr[right];
//            arr[right]=temp;
//            left++;
//            right--;
//        }
//
//        String s2=new String(arr);
//
//        if(s1.equals(s2)){
//            System.out.print("true");
//        }
//        System.out.println(s1);
//
//        System.out.print(s2);


//        String s="";
//        char[] arr=s.toCharArray();
//        HashMap<Character,Integer> map=new HashMap<>();
//        int left=0;
//        int right=0;
//        if(s.isEmpty()){
//            System.out.print("0");
//            return;
//        }
//        int max_len=Integer.MIN_VALUE;
//        while(left<arr.length){
//            if(right==arr.length){
//                break;
//            }
//            if(left!=right) {
//                if (map.containsKey(arr[right])) {
//                    int len = right - left;
//                    if (len > max_len) {
//                        max_len = len;
//                    }
//                    map.remove(arr[left]);
//                    left++;
//
//                } else {
//                    int len = right - left;
//                    if (len > max_len) {
//                        max_len = len;
//                    }
//                    map.put(arr[right], right);
//                    right++;
//                }
//            }
//                else{
//                map.put(arr[right], right);
//                right++;
//                }
//            }
//        System.out.print(max_len);
//
//

//        String S1="ab";
//        String s2="eidaboo";
//
//        char[] arr=s2.toCharArray();
//        String sum="";
//        for(int i=0;i<arr.length;i++){
//            if (i<S1.length()){
//                sum+=arr[i];
//                if(sum.equals(S1)){
//                    System.out.print("True");
//                    return;
//                }
//            }
//
//            else if(S1.length()<arr.length){
//                sum=sum.substring(1,i-s.charAt());
//                if(sum.equals(S1)){
//                    System.out.print("True");
//                    return;
//                }
//            }
//
//        }
//
//
//

//        String s1 = "ab";
//        String s2 = "eidaboo";
//
//        if (s1.length() > s2.length()) {
//            System.out.println(false);
//            return;
//        }
//
//        String sum = "";
//
//        for (int i = 0; i < s2.length(); i++) {
//            sum += s2.charAt(i);
//
//            if (sum.length() > s1.length()) {
//                sum = sum.substring(1);
//            }
//
//            if (sum.length() == s1.length()) {
//                char[] a = sum.toCharArray();
//                char[] b = s1.toCharArray();
//
//                Arrays.sort(a);
//                Arrays.sort(b);
//
//                if (Arrays.equals(a, b)) {
//                    System.out.println(true);
//                    return;
//                }
//            }
//        }
//
//        System.out.println(false);

//
//        String s = "4206";
//        char[] arr = s.toCharArray();
//        int num = Integer.parseInt(s);
//
//        String max_num_o="";
//        for (int i = 0; i < arr.length; i++) {
//
//            char last = arr[arr.length - 1];
//            int nu = Character.getNumericValue(last);
//            if (nu % 2 != 0) {
//                System.out.print(s);
//            }
//            else{
//
//                for(int j=0;j<arr.length;j++){
//                    int max_num=0;
//                    char ne=arr[i];
//                    int no=Character.getNumericValue(ne);
//                    if (no % 2 == 0){
//                        continue;
//
//                    }
//                    else if(max_num<no){
//                        max_num=no;
//                        max_num_o=Integer.toString(max_num);
//                    }
//                }
//            }
//
//
//        }
//        System.out.print(max_num_o);
String s="345426";
for(int i=s.length()-1;i>=0;i--){
    char digit = s.charAt(i);
    if ((digit - '0') % 2 != 0){
        String s1=s.substring(0, i + 1);
        System.out.print(s1);
        break;
    }
}

    }}