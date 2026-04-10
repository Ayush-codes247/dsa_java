package com.ayush.JavaCodes.questions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Divisor {
    public static void main(String[] args) {
        System.out.println(divisor(36));
    }
    public static List<Integer> divisor(int n){
        List<Integer> list = new ArrayList<>();
        for(int i =1; i < Math.sqrt(n); i++){
            if(n % i == 0) list.add(i);
            if(i != n/i && n %(n/i) == 0) list.add(n/i);
        }
        Collections.sort(list);
        return list;
    }
}
