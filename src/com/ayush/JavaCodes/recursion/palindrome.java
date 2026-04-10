package com.ayush.JavaCodes.recursion;

public class palindrome {
    static int rev(int n){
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

    static boolean palin(int n){
        return n == rev(n);
    }

    public static void main(String[] args) {
        int n = 1234321;
        if(palin(n) == true)
        System.out.println("The given number " + n + " is Palindrome");
        else
        System.out.println("The given number" + n + "is not Palindrome");
    }
}
