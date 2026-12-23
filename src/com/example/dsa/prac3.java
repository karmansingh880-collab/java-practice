package com.example.dsa;

public class prac3 {
    public static void main(String[] ags){
    int[] arr={7,1,5,3,6,4};
    int min=arr[0];
    int maxProfit=0;
        for(int i=1;i<arr.length;i++){
            if(arr[i]<min){
                min=arr[i];}
            int profit=arr[i]-min;
            if(profit > maxProfit){
                maxProfit = profit;
            }
            }System.out.print(maxProfit);


        }

        }



