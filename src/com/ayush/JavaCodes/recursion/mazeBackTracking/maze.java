package com.ayush.JavaCodes.recursion.mazeBackTracking;

import java.util.ArrayList;

public class maze {
    public static void main(String[] args) {
        System.out.println(noOfWays(4,3));
        path("" , 3, 3);
        System.out.println(path1("" , 3, 3));
    }

    static int noOfWays(int row , int col){
        if(row == 1 || col == 1){
            return 1;
        }

        int left = noOfWays(row - 1 , col);
        int right = noOfWays(row , col - 1);

        return left + right ;
    }

    static void path(String p , int row , int col){
        if(row == 1 && col == 1){
            System.out.println(p);
            return;
        }

        if(row > 1){
            path(p + 'D' , row - 1 , col);
        }
        if(col > 1){
            path(p + 'R' , row , col - 1);
        }
    }

    static ArrayList<String> path1(String p , int row , int col){
        if(row == 1 && col == 1){
           ArrayList<String> list = new ArrayList<>();
           list.add(p);
           return list ;
        }

        ArrayList<String> list = new ArrayList<>();

        if(row > 1){
            list.addAll(path1(p + 'D' , row - 1 , col));
        }
        if(col > 1){
            list.addAll(path1(p + 'R' , row , col - 1));
        }

        return list;
    }
}
