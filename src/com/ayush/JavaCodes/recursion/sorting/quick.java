package com.ayush.JavaCodes.recursion.sorting;

import java.util.Arrays;

/*
1. Pivot : Choose any element that acts like reference point
2. After the first pass, all the elements < pivot will be on the left side of pivot and all the elements > pivot will be on the right side of pivot.
3. After every pass, you put the pivot at the correct position.
 */
public class quick {

    public static void main(String[] args) {
        int arr[] = {23, 56, 21, 46, 24, 11, 0, 9, 22};
        quickSort(arr, 0, arr.length - 1);
        System.out.println(Arrays.toString(arr));
    }
    static void quickSort(int arr[] , int low , int high){
        int s = low;
        int e = high;
        int m = s + (e - s)/2;
        int pivot = arr[m];

        while(s<=e){
            if(low >= high){
                return;
            }
            while(arr[s] < pivot){
                s++ ;
            }
            while(arr[e] > pivot){
                e-- ;
            }

            if(s<=e){
                int tmp = arr[s];
                arr[s] = arr[e];
                arr[e] = tmp;
                s++ ;
                e-- ;
            }
        }

        quickSort(arr , low , e);
        quickSort(arr, s, high);
    }
}
