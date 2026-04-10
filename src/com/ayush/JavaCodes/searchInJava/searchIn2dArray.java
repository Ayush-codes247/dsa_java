package com.ayush.JavaCodes.searchInJava;

import java.util.Arrays;

public class searchIn2dArray {
    public static int[] search(int [][] arr , int target){
        for (int row = 0 ; row<arr.length; row++){
            for(int col = 0; col <arr[row].length ; col++){
               if (arr[row][col] == target){
                return new int[] {row,col};
               }
            }
        }
        return new int[]{-1,-1};
    }

    public static int MAX(int[][] arr){
        int max = Integer.MIN_VALUE;
        for (int[] ints : arr) {
            for (int element : ints) {
               if (element> max){
                max=element;
               }
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int [][] arr = {
            {12, 13 ,17},
            {19,43,48,62},
            {98,76,88},
            {12,45}
        };
        int target = 76;
        int[] ans = search(arr , target);

        System.out.println(Arrays.toString(ans));
        System.out.println(MAX(arr));
    }
}
