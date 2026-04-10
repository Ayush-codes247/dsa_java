package com.ayush.JavaCodes.recursion.sorting;
/* 1. Divide an array in two parts.
 * 2. Get both parts sorted via recursion.
 * 3. Merge the sorted parts.
 */

import java.util.Arrays;

public class mergeSort {
    public static void main(String[] args) {
        int[] arr = {5, 4, 3, 2, 1};
        arr = sortMerge(arr);
        System.out.println(Arrays.toString(arr));
    }

    static int[] sortMerge(int[] arr){
        if(arr.length == 1){
            return arr;
        }

        int mid = arr.length/2 ;

        int[] left = sortMerge(Arrays.copyOfRange(arr , 0 , mid));
        int[] right = sortMerge(Arrays.copyOfRange(arr , mid , arr.length));

        return merge(left , right);
    }

    static int[] merge(int[] first , int[] second){
        int[] merged = new int[first.length + second.length];
        int i = 0;
        int j = 0;
        int k = 0;

        while(i<first.length && j < second.length){
            if(first[i] < second[j]){
                merged[k] = first[i];
                i++;
            }
            else{
                merged[k] = second[j];
                j++;
            }
            k++ ;
        }

        // it may be possible that one of the arrays may not be finished, copy the remaining elements
        while(i< first.length){
            merged[k] = first[i];
            k++ ;
            i++ ;
        }

        while(j < second.length){
            merged[k] = second[i];
            k++ ;
            j++ ;
        }

        return merged ;
    }
}
