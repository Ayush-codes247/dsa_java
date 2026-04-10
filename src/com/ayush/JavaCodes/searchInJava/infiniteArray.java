package com.ayush.JavaCodes.searchInJava;

public class infiniteArray {

    public static void main(String[] args) {
        int arr[] = {3, 5, 7, 9, 11, 17, 20, 25, 50, 80, 90, 100, 120, 132};
        int target = 25;
        System.out.println(ans(arr,target));
    }

    static int ans(int arr[] , int target){
        //find the range
        //start with chunk of size 2
        int start =0;
        int end=1;
        //condition for target to lie in range
        while(target > arr[end]){
            //keep doubling the size of chunk
            int tmpStart = end + 1;
            end = end + (end- start + 1)*2;
            start = tmpStart;
        }
        return binarySearch(arr,target,start,end);
    }
    public static int binarySearch(int a[] , int key, int start , int end) {

        {
            boolean isAsc = a[start] < a[end];
            while(start<=end){
                int mid = start + (end - start)/2; // (lo+hi) might exceed the range of int for some absurd case

            if(a[mid] == key){
                return mid;
            }

            if(isAsc){
                if(key<a[mid]){
                    end = mid -1 ;
                }
                if(key>a[mid]){
                    start= mid + 1;
                }
            }
                else {
                if(key>a[mid]){
                    end = mid -1 ;
                }
                if(key<a[mid]){
                    start= mid + 1;
                }
            }
        }
        return -1;
    }
}
}
