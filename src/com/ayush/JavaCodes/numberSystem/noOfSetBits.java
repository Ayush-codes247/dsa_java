package com.ayush.JavaCodes.numberSystem;

public class noOfSetBits {
    public static void main(String[] args) {
        int n = 2345;
        // Method-1
        // int counter = 0;
        // while(n>0){
        //     if((n & 1) == 1){
        //         counter++ ;
        //     }
        //     n = n >> 1;
        // }
        // System.out.println(counter);

        System.out.println(Integer.toBinaryString(n));
        System.out.println(setBits(n));
    }
        // Method - 2
    public static int setBits(int n){
        int counter = 0;
        while(n>0){
            counter++;
            n = n - (n & -n); // (n & -n) gives the right most set bit subtracting that with n , removes that setbit and loop runs till all the setbits are removed making the counter equal to the number of setbits
        }
        return counter;
    }

}
