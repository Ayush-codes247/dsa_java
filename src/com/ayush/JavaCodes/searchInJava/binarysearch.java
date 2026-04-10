package com.ayush.JavaCodes.searchInJava;

public class binarysearch {
    public static int search(int arr[] , int target) {

        int start= 0 ;
        int end =arr.length -1;
        {
            boolean isAsc = arr[start] < arr[end];
            while(start<=end){
                int mid = start + (end - start)/2; // (lo+hi) might exceed the range of int for some absurd case

            if(arr[mid] == target){
                return mid;
            }

            if(isAsc){
                if(target<arr[mid]){
                    end = mid -1 ;
                }
                if(target>arr[mid]){
                    start= mid + 1;
                }
            }
                else {
                if(target>arr[mid]){
                    end = mid -1 ;
                }
                if(target<arr[mid]){
                    start= mid + 1;
                }
            }
        }
        return -1;
    }
}

    public static void main(String[] args) {
        int arr [] = {97, 85, 76, 45, 33, 28, 22, 19, 13, 3, 0, -1 , -24, -36};
        int target = 28;
        System.out.println(search(arr , target));
    }
}
