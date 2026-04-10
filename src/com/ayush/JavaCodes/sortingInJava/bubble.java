package com.ayush.JavaCodes.sortingInJava;

import java.util.Arrays;

public class bubble {
    static void bubbleSort(int[] arr){
        boolean swapped;
        for(int i = 0; i<arr.length; i++){
            swapped = false;
            for(int j = 1; j<arr.length - i; j++){
                if(arr[j]<arr[j-1]){
                    int tmp = arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1]= tmp;
                    swapped = true;
                }
            }
            if(!swapped){
                break;
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {72, 34, -45, 56, 0, -12, 22, 29};
        bubbleSort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
