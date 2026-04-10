package recursion.sorting;

import java.util.Arrays;

public class recSelection {
    public static void main(String[] args) {
        int arr[] = {2, 4, 3, 1, 8};
        int lastIndex = arr.length - 1;
        selection(arr , 0 , 0 , lastIndex);
        System.out.println(Arrays.toString(arr));
    }

    static void swap(int arr[] , int f , int s){
        int temp = arr[f];
        arr[f] = arr[s];
        arr[s] = temp;
    }

    static void selection(int arr[] , int maxValueIndex , int pointer , int lastIndex){
        if(lastIndex == 0){
            return ;
        }
        if(pointer < lastIndex){
            if(arr[pointer] > arr[maxValueIndex]){
                selection(arr , pointer , pointer + 1 , lastIndex);
            }else{
                selection(arr , maxValueIndex , pointer + 1 , lastIndex);
            }
        }

        else{
            swap(arr , maxValueIndex , lastIndex);
            selection(arr , 0 , 0 , lastIndex - 1);
        }
    }
}
