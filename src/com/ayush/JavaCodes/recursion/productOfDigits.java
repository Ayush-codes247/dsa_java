package com.ayush.JavaCodes.recursion;

public class productOfDigits {
    static int digitsProduct(int n){
        if( n % 10 == n){
            return n;
        }
        return (n % 10) * digitsProduct(n/10);
    }

    public static void main(String[] args) {
        System.out.println(digitsProduct(39589));
    }
}
