package com.ayush.JavaCodes.numberSystem;

public class powerOfTwo {
    public static void main(String[] args) {
        int n = 32; // note n = 0 is exception case , if n = 0 , return false manually
        boolean ans = (n & (n-1)) == 0;
        System.out.println(ans);
    }
}
