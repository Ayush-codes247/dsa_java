package com.ayush.JavaCodes.recursion.searching;

public class binarysearch {
    static int binarySearch(int arr[], int target, int start , int end){
        while(start <= end){
            int mid = start + (end-start)/2;
            if(arr[mid] == target){
                return mid;
            }
            if(target>arr[mid]){
                return binarySearch(arr , target, mid + 1 , end);
            }
            else {
                return binarySearch(arr , target , start , end - 1);
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int arr[] = {12, 14, 17, 19, 34, 56, 108, 118, 129};
        int target = 67;
        System.out.println(binarySearch(arr, target, 0 , arr.length - 1));
    }
}
