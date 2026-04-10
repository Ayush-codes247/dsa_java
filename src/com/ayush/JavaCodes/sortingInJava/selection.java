package com.ayush.JavaCodes.sortingInJava;

import java.util.Arrays;

public class selection {

    public static void main(String[] args) {
        int[] arr = {5, 4, 3, 2, 1};
        selectionSort(arr);
        System.out.println(Arrays.toString(arr));
    }


    static void selectionSort(int[] arr){
        for(int i = 0; i< arr.length ; i++){
            //find the max item in the remaining unsorted array
            int last = arr.length - i - 1;
            int indexOfMax = getIndexOfMax(arr , 0 , last);
            //swap the max item with the last unsorted index item
            swap(arr , indexOfMax , last);
        }
    }

        static int getIndexOfMax(int[] arr , int start , int end){
            int max = start;
            for(int i = start; i<=end ; i++){
                if(arr[max]<arr[i]){
                    max = i;
                }
            }
            return max;
        }

        static void swap(int[] arr , int first , int second){
            int temp = arr[first];
            arr[first] = arr[second];
            arr[second] = temp;
        }
}

