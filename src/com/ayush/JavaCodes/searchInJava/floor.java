package com.ayush.JavaCodes.searchInJava;

public class floor {
    // return index of : greatest number <= target;
    public static int Floor(int a[] , int target){
        int start=0;
        int end = a.length -1;
        boolean isAsc = a[start]<= a[end];

        while(start<= end){
            int mid = start + (end - start)/2 ;

            if(a[mid] == target){
                return mid;
            }

            if(isAsc){
                if(a[start]>target){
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
                if(a[end] > target){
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
        if(isAsc) return end;
        else return start;
}

    public static void main(String[] args) {
        int array[] = {2, 4, 6, 7, 11, 14, 18, 20, 21};
        int target = 3;

        System.out.println(Floor(array,target));
    }
}

