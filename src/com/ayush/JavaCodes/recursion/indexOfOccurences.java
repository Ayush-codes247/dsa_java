package com.ayush.JavaCodes.recursion;

import java.util.ArrayList;

public class indexOfOccurences {
    static ArrayList<Integer> list = new ArrayList<>();
    static void findAllIndex(int arr[] , int index , int target){
        if(index == arr.length){
            return;
        }
        if(arr[index] == target){
            list.add(index);
        }
        findAllIndex(arr , index + 1 , target);
    }

    public static void main(String[] args) {
        int arr[] = {12, 44, 24, 13, 12, 12, 23, 12};
        findAllIndex(arr , 0 , 12);
        System.out.println(list);
    }
}
