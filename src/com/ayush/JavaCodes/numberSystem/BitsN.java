package com.ayush.JavaCodes.numberSystem;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BitsN {
    static int MOD = 1000000007;
    public static void main(String[] args) {
        int n = 13;
        int[][] queries = {{1,2}, {1,1}};
        int[] powers =  powerArray(n);
        int[] ans = productQueries(n, queries);
        System.out.println(Arrays.toString(ans));
        System.out.println(Arrays.toString(powers));
    }
    public static int[] productQueries(int n, int[][] queries) {
        int[] powers = powerArray(n);
        int[] answers = new int[queries.length];
        for(int i = 0; i < queries.length; i++){
            long product = 1;
            int left = queries[i][0];
            int right  = queries[i][1];
                for(int j = left; j <= right; j++){
                    product = (1L * product * powers[j]) % MOD;
                }
            answers[i] = (int)((product % MOD + MOD) % MOD);
        }
        return answers;
    }
    static int[] powerArray(int n){
        List<Integer> powers= new ArrayList<Integer>();
        int p = 0;
        while(n > 0){
            if((n&1) == 1){
                powers.add(1 << p);
            }
            n = n>>>1;
            p++;
        }
        return powers.stream().mapToInt(i->i).toArray();
    }
}
