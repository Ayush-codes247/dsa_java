package recursion.sorting;

import java.util.Arrays;

public class inPlaceMerge {
    public static void main(String[] args) {
        int arr[] = {2, 4, 5, 1, 3};
        inPlaceMergeSort(arr, 0 , arr.length);
        System.out.println(Arrays.toString(arr));
    }

    static void inPlaceMergeSort(int[] arr , int s , int e){
        if(e - s == 1){
            return;
        }

        int mid = (s + e)/2 ;

        inPlaceMergeSort(arr, s , mid);
        inPlaceMergeSort(arr , mid , e);

        mergeInPlace(arr , s , mid , e);
    }

    static void mergeInPlace(int[] arr , int s, int m , int e){
        int merge[] = new int[e - s];
        
        int i = s;
        int j = m;
        int k =0;

        while(i < m && j < e){
            if(arr[i] < arr[j]){
                merge[k] = arr[i];
                i++ ;
            }
            else{
                merge[k] = arr[j];
                j++ ;
            }
            k++ ;
        }

        while( i < m){
            merge[k] = arr[i];
            i ++ ;
            k ++ ;
        }

        while( j < e){
            merge[k] = arr[j];
            j++ ;
            k++ ;
        }

        for(int l = 0 ; l < merge.length ; l++){
            arr[s+l] = merge[l];
        }
    }
}
