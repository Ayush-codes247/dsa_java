package com.ayush.JavaCodes.recursion;

public class fibonacci {
    static int fibNumbers(int n){
        if( n < 2){
            return n;
        }
        return fibNumbers(n-1) + fibNumbers(n-2); // This is called recurrence relation.
    }
    public static void main(String[] args) {
        System.out.println(fibNumbers(6));
    }
}
