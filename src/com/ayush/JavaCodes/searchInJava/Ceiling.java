package com.ayush.JavaCodes.searchInJava;

public class Ceiling {
    // return index of : Smallest number >= target;
    public static int ceiling(int a[] , int target){
        int start=0;
        int end = a.length -1;
        boolean isAsc = a[start]<= a[end];

        while(start<= end){
            int mid = start + (end - start)/2 ;

            if(a[mid] == target){
                return mid;
            }

            if(isAsc){
                if(a[end]< target){
                    return -1;
                }
                if(a[mid]<target){
                    start = mid +1;
                }
                if(a[mid]>target){
                    end = mid - 1;
                }
            }
            else{
                if(a[start]<target){
                    return -1;
                }
                if(a[mid]>target){
                    start = mid +1;
                }
                if(a[mid]<target){
                    end = mid - 1;
                }
            }
        }
        if(isAsc) return start;
        else return end;
}

    public static void main(String[] args) {
        int array[] = {97, 85, 76, 45, 33, 28, 22, 19, 13, 3, 0, -1 , -24, -36};
        int target = 90;

        System.out.println(ceiling(array,target));
    }
}
