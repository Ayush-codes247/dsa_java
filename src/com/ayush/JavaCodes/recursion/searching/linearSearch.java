package com.ayush.JavaCodes.recursion.searching;

public class linearSearch {
    static int search(int arr[] , int target){
        return helper(arr , 0 , target);
    }

    static int helper(int arr[] , int index , int target){
        int end = arr.length;
        if(index == end){
            return -1;
        }
        if(arr[index] == target){
            return index;
        }
        else
        return helper(arr , index + 1 , target);
    }

    public static void main(String[] args) {
        int arr[] = {1, 4, 5, 6, 7, 9};
        int target = 7;
        System.out.println("The target is at index : " + search(arr, target));
    }
}
