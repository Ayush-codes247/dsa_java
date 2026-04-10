package recursion.sorting;

public class checkSorted {
    static boolean isSorted(int arr[]){
        return helper(arr , 0);
    }

    static boolean helper(int arr[] , int index){
        if(index == arr.length - 1){
            return true;
        }
        else{
            return arr[index] < arr[index+1] && helper(arr , index + 1);
        }
    }

    public static void main(String[] args) {
        int arr[] = {1, 2, 5, 7, 6, 13, 24};
        boolean ans = isSorted(arr);
        System.out.println("The give array is Sorted? " + ans);
    }
}
