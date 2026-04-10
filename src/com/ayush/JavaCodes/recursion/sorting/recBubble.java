package recursion.sorting ;

import java.util.Arrays;

public class recBubble {
    public static void main(String[] args) {
        int arr[] = {4, 3, 2, 1};
        sortBubble(arr , 0 , arr.length - 1);
        System.out.println(Arrays.toString(arr));
    }

    static void swap(int arr[] ,int first , int second){
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;    
    }

    static void sortBubble(int arr[] , int pointer , int index){
        if(index == 0){
            return;
        }
        if(pointer < index){
            if(arr[pointer] > arr[pointer + 1]){
                swap(arr ,pointer , pointer + 1);
            }
            sortBubble(arr, pointer + 1 , index);
        }
        else{
            sortBubble(arr , 0 , index - 1);
        }
    }
}

