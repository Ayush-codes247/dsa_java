package com.ayush.JavaCodes.questions;

public class Armstrong {
    public static void main(String[] args) {
        System.out.println(armNum(153));
    }

    public static boolean armNum(int n) {
        if(n == 0) return true;
        if(n < 0) return false;
        int digits = (int)(Math.log10(n)) + 1;
        int givenNum = n;
        int sum = 0;
        while(n > 0){
            sum += (int)Math.pow(n%10, digits);
            n = n/10;
        }

        return sum == givenNum;
    }


}
