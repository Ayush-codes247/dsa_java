package com.ayush.JavaCodes.numberSystem;

public class evenOrOdd{
    private static boolean isOdd(int n){
        return (n & 1) == 1;
        // & operator takes the given number and convert it to binary form.
        // taking & of any number with 1 , results in the number (so zero remains zero and one remains one)
        // & 1 means checking the last binary digit of n with 1 , if it gives 1 then it is odd bcoz 2^0 * 1 = 1 gives odd .
    }

    public static void main(String[] args) {
        int n = 67;
        System.out.println(isOdd(n));
    }
}
