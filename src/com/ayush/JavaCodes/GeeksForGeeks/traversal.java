package com.ayush.JavaCodes.GeeksForGeeks;

public class traversal {
    public static void main(String[] args) {
//        int[] arr = {1, 2, 3 , 4,};
//        for(int i : arr){
//            System.out.println("At index: " + i);
//        }
        int n = 186;
        int sum = 0;
        while(n > 0){
            int digit = n % 10;
            sum += digit;
            n /= 10;
        }
        System.out.println(sum);
    }
}
