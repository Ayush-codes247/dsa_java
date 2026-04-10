package com.ayush.JavaCodes.GeeksForGeeks;

import java.util.Scanner;

public class HcfLcm {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int m = scan.nextInt();
        int hcf = HCF(n,m);
        int lcm = LCM(n, m);
        System.out.println(hcf);
        System.out.println(lcm);
    }

    private static int HCF(int n, int m) {
        if(m>n) {
            int max = 1;
            for (int i = 2; i <= n; i++) {
                if (m % i == 0 && n % i == 0) {
                    if (i > max) max = i;
                }
            }
            return max;
        }
        else{
            int max = 1;
            for (int i = 2; i <= m; i++) {
                if (m % i == 0 && n % i == 0) {
                    if (i > max) max = i;
                }
            }
            return max;
        }
    }

    static int LCM(int n, int m){
        int hcf = HCF(n, m);
        return (n * m)/hcf ;
    }
}
