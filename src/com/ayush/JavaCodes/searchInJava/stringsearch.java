package com.ayush.JavaCodes.searchInJava;

public class stringsearch
{
    static boolean strsearch(String str , char target){
        if (str.length()==0){
            return false;
        }
        for(int i = 0 ; i<str.length(); i++){
        if(target== str.charAt(i)){
        return true;
        }
    }
    return false;
}

public static void main (String [] args){
    String name = "Ayush";
    char target = 's';
    System.out.println(strsearch(name,target));
}
}
