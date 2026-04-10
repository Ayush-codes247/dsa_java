package com.ayush.JavaCodes.recursion.string;

import java.util.HashSet;
import java.util.Set;

public class permutations {
    public static void main(String[] args) {
        permute("" , "abc");
        System.out.println(Permute("" , "aabac"));
        System.out.println(permuteCount("" , "abc"));
    }
    static void permute(String p , String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }

        char ch = up.charAt(0);

        for(int i = 0 ; i <= p.length() ; i ++){
            String f = p.substring(0,i);
            String s = p.substring(i , p.length());
            permute(f + ch + s , up.substring(1));
        }
    }

    static Set<String> Permute(String p , String up){

        if(up.isEmpty()){
            Set<String> list = new HashSet<>();
            list.add(p);
            return list;
        }
        char ch = up.charAt(0);
        Set<String> ans = new HashSet<>();

        for(int i = 0 ; i <= p.length() ; i++){
            String f = p.substring(0, i);
            String s = p.substring(i, p.length());
            ans.addAll(Permute(f + ch + s , up.substring(1)));
        }
       return ans;
    }

    static int permuteCount(String p , String up){
        if(up.isEmpty()){
            return 1;
        }

        char ch = up.charAt(0);
        int count = 0;

        for(int i = 0 ; i <= p.length() ; i ++){
            String f = p.substring(0,i);
            String s = p.substring(i , p.length());
            count = count + permuteCount(f + ch + s , up.substring(1));
        }
        return count;
    }
}
