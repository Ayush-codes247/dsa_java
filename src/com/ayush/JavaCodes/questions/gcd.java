package com.ayush.JavaCodes.questions;

public class gcd {
    public static void main(String[] args) {
        System.out.println(hcf(36, 60));
    }

    public static int hcf(int n, int m){
        int dividend = Math.max(n, m);
        int divisor = Math.min(n, m);

        while(divisor != 0){
            int rem = dividend % divisor;
            dividend = divisor;
            divisor = rem;

        }
        return dividend;
    }
}
