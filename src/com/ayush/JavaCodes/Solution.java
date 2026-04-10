package com.ayush.JavaCodes;

class Solution {
    public static void main(String[] args) {
        String ans = reversePrefix("xyz", 3);
        System.out.println(ans);
    }
    public static String reversePrefix(String s, int k) {
        StringBuilder x = new StringBuilder();
        for(int i = 0; i < k; i++){
            x.append(s.charAt(k - i - 1));
        }
        s = s.substring(k);
        x.append(s);
        return x.toString();
    }
}
