package com.ayush.JavaCodes.hashing;

import java.util.HashMap;

public class Hash {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 1, 2, 2, 2};
        char[] b = {'a', 'b', 'c', 'a', 'd', 'e', 'b', 'f', 'g', 'a', 'h', 'c', 'i', 'j', 'e'};
        int maxVal = 12;
        int num = 2;
        System.out.println(inbuiltHashMap(a, 2));
//        System.out.println(hashmap(a, maxVal, num));
        System.out.println(charHashMap(b, 'e'));
    }
    static int inbuiltHashMap(int[] a, int num){
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int entry : a){
            map.put(entry, map.getOrDefault(entry,0) + 1);
        }
        return map.get(num);
    }
    static int hashmap(int[] a, int maxVal, int num){
        int[] hash = new int[maxVal + 1];
        for (int entry : a) {
            hash[entry] += 1;
        }
        return hash[num];
    }
    static int charHashMap(char[] a, char x) {
        int[] hash = new int[26];
        for (char c : a) {
            hash[c - 'a'] += 1;
        }
        return hash[x - 'a'];
    }

}
