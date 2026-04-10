package com.ayush.JavaCodes.numberSystem;

public class findSingleNumber {
    static int singleNumber(int[] arr){
        int result = 0;
        for(int i = 0; i<32 ; i++){
            int sum = 0;
            for(int num : arr){
            sum += (num >> i) & 1;
            }
            sum %= 3 ;
            result |= (sum << i);
        }
        return result;
    }

    public static void main(String[] args) {
        int arr[] = {2, 3, 4, 6, 3, 4, 3, 2, 2, 4};
        System.out.println(singleNumber(arr));
    }
}
