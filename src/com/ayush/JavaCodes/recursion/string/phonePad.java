package com.ayush.JavaCodes.recursion.string;

import java.util.ArrayList;

public class phonePad {

    public static void main(String[] args) {
        keypad("" , "21");
        System.out.println(keypad2("" , "12"));
    }
    static void keypad(String p , String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }

        int digit = up.charAt(0) - '0'; //This converts '2' to 2.

        for(int i = (digit - 1) * 3 ; i < digit * 3 ; i ++){
            char ch = (char)('a' + i);
            keypad(p + ch , up.substring(1));
        }
    }

    static ArrayList<String> keypad2(String p , String up){
        if(up.isEmpty()){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        int digit = up.charAt(0) - '0';
        ArrayList<String> ans = new ArrayList<>();

        for(int i = (digit - 1)*3 ; i < digit*3 ; i++){
            char ch = (char)('a' + i);
            ans.addAll(keypad2(p + ch , up.substring(1)));
        }
        return ans;
    }
}
