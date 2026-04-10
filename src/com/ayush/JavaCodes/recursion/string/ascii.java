package com.ayush.JavaCodes.recursion.string;

import java.util.ArrayList;

public class ascii {
    static void subSeqWithAscii(String p , String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }
        
        char ch = up.charAt(0);
        subSeqWithAscii(p + up.charAt(0), up.substring(1) );
        subSeqWithAscii(p , up.substring(1));
        subSeqWithAscii(p + (ch+0) , up.substring(1));
    }

    static ArrayList<String> subSeqRetAscii(String p , String up){
        if(up.isEmpty()){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }

        char ch = up.charAt(0);
        ArrayList<String> first = subSeqRetAscii(p + ch , up.substring(1));
        ArrayList<String> second = subSeqRetAscii(p , up.substring(1));
        ArrayList<String> third = subSeqRetAscii(p + (ch+0) , up.substring(1));

        first.addAll(second);
        first.addAll(third);
        return first;
    }

    public static void main(String[] args) {
        subSeqWithAscii("" , "abc");
        System.out.println(subSeqRetAscii("" , "abc"));
    }
}
