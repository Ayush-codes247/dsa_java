package com.ayush.JavaCodes.searchInJava;

public class EvenDigits {
    static int counter(int[] nums){
       int count = 0 ;
       for(int i = 0; i< nums.length ; i++) {
        if(even(nums[i]))
        count++;
       }
       return count;
    }

    static int digits2(int num){
        if(num < 0){
            num = num *-1;
        }
        return (int)(Math.log10(num)) + 1;
    }
    static int digits(int num){
        if (num <0){
            num = num * -1;
        }

        if( num == 0){
            return 1;
        }
        int digits=0;
        while(num > 0){
            digits++;
            num /=10;
        }
        return digits;
    }

    static boolean even(int n){
        int numberOFDigits = digits(n);
        return numberOFDigits % 2 == 0;
    }

    public static void main(String[] args) {
        int [] nums = {12 , 345 ,2 , 60 , 7896};
        System.out.println(counter(nums));

        System.out.println(digits2(-26732));
    }
}
