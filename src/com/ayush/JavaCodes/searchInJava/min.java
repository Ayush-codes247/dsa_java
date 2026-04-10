package com.ayush.JavaCodes.searchInJava;

public class min {

    public static int findMin(int[] arr){
        if(arr.length==0)
        return -1;

        int cur = arr[0];
        for(int i = 1; i<arr.length ; i++){
            if(arr[i]<cur){
                cur = arr[i];
            }
        }
        return cur;
    }
    public static void main(String[] args) {
        int arr[] = {18,11,-7,9,25,23};
        System.out.println(findMin(arr));
    }
}
