package com.ayush.JavaCodes.recursion;

public class reverse {
    static int sum = 0;

    static void rev1(int n){
        if(n == 0){
            return;
        }
        int rem = n % 10;
        sum = sum*10 + rem;
        rev1(n/10);
    }

    static int rev2(int n){
        /*Sometimes you  might need some additional variables int the argument , in such cases make helper functions*/
        int base = 10;
        int digits = (int)(Math.log(n)/Math.log(base)) + 1;
        return helper(n , digits);
    }

    static int helper(int n , int digits){
        if(n % 10 == n){
            return n;
        }
        return (n%10)*(int)Math.pow(10,digits-1) + helper(n/10 , digits-1);
    }
    public static void main(String[] args) {
        rev1(2341);
        System.out.println(sum);
        System.out.println(rev2(4392));
    }
}
