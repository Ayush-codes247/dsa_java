package com.ayush.JavaCodes.recursion;

public class sumOfDigits {
    static int digitsSum(int n){
        if( n == 0){
            return 0;
        }
        return (n % 10) + digitsSum(n/10);
    }

    public static void main(String[] args) {
        System.out.println(digitsSum(39589));
    }
}
