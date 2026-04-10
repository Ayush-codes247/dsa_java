package com.ayush.JavaCodes.numberSystem;

public class ithBit {
    public static void main(String[] args) {
        int x = 25;
        System.out.println(findithBit(x));
    }

    static int findithBit(int n){
        return (n & ( 1 << (n-1)));
    }
}
