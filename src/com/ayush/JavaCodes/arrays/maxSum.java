package com.ayush.JavaCodes.arrays;

public class maxSum {
    public static void main(String[] args) {
        int arr[][] = {{1,2,3,4} , {2, 3, 4, 5} ,{3, 4, 5, 18} , {4, 5, 6, 7}};
        System.out.println("The max sum of a row is " + MaxSum(arr));
        System.out.println("The row with max sum is " + index(arr));
    }

    static int MaxSum(int arr[][]){
        int maxSum = Integer.MIN_VALUE ;
        for(int row = 0 ; row < 4 ; row ++){
            int sum = 0;
            for(int col = 0 ; col < 4 ; col ++){
                sum += arr[row][col];
            }
            if(maxSum < sum){
                maxSum = sum;
            }
        }
        return maxSum;
    }

    static int index(int arr[][]){
        int maxSum = Integer.MIN_VALUE ;
        int maxSumRow = 0;
        for(int row = 0 ; row < 4 ; row ++){
            int sum = 0;
            for(int col = 0 ; col < 4 ; col ++){
                sum += arr[row][col];
            }
            if(maxSum < sum){
                maxSum = sum;
                maxSumRow = row;
            }
        }
        return maxSumRow;
    }
}
