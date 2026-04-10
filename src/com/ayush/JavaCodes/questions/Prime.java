package com.ayush.JavaCodes.questions;

public class Prime {
    public static void main(String[] args) {
        System.out.println(isPrime(78));
    }
    static boolean isPrime(int n){
        if(n <= 1){
            return false;
        }
        boolean isPrime = true;
        for(int i = 3; i < Math.sqrt(n); i++) {
            if (n % i == 0) {
                isPrime = false;
                break;
            }
        }
        return isPrime;
    }
}
