package com.ayush.JavaCodes.recursion;

public class factorial {
    static int fct(int n){
        if(n == 1 || n == 0){
            return 1;
        }
        return n*fct(n-1);
}


    public static void main(String[] args) {
        System.out.println(fct(5));
    }
}
