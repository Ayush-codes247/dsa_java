package com.ayush.JavaCodes.searchInJava;

public class maxWealth {
    public static int wealth(int acc [][]){
        int maxWealth = Integer.MIN_VALUE;

        for (int[] person : acc) {
            int wealth =0;
            for (int account : person) {
                wealth += account;
            }
            if(wealth > maxWealth){
                maxWealth = wealth;
            }
        }
        return maxWealth;
    }

    public static void main(String[] args) {
        int acc [][] = {
            {1,2,3},
            {3,2,1}
        };
        System.out.println(wealth(acc));
    }
}
