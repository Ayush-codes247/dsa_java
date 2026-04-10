package com.ayush.JavaCodes;

import java.util.Arrays;

class Tutorial {
public static void main(String[] args) {
    int arr[] = {2, 4, 5, 1, 3};
    mergeSortInPlace(arr, 0 , arr.length);
    System.out.println(Arrays.toString(arr));
}

    static void mergeSortInPlace(int[] arr, int s, int e) {
        if (e - s == 1) {
            return;
        }

        int mid = (s + e) / 2;

        mergeSortInPlace(arr, s, mid);
        mergeSortInPlace(arr, mid, e);

        mergeInPlace(arr, s, mid, e);
    }

    private static void mergeInPlace(int[] arr, int s, int m, int e) {
        int[] mix = new int[e - s];

        int i = s;
        int j = m;
        int k = 0;

        while (i < m && j < e) {
            if (arr[i] < arr[j]) {
                mix[k] = arr[i];
                i++;
            } else {
                mix[k] = arr[j];
                j++;
            }
            k++;
        }

        // it may be possible that one of the arrays is not complete
        // copy the remaining elements
        while (i < m) {
            mix[k] = arr[i];
            i++;
            k++;
        }

        while (j < e) {
            mix[k] = arr[j];
            j++;
            k++;
        }

        for (int l = 0; l < mix.length; l++) {
            arr[s+l] = mix[l];
        }
    }
}
// class Solution {
//     public static int firstMissingPositive(int[] nums) {
//         int i = 0;
//         while(i< nums.length){
//             int correctIndex = nums[i] - 1;
//             if(nums[i] > 0 && nums[i] < nums.length && nums[i] != nums[correctIndex]){
//                 swap(nums , i , correctIndex);
//             }
//             else i++;
//         }


//             for(int index = 0; index < nums.length ; index++){
//                 if(nums[index] != index + 1){
//                     return index + 1;
//                 }
//             }
//             return nums.length;
//         }



//     static void swap(int[] nums , int first , int second){
//         int temp = nums[first];
//         nums[first] = nums[second];
//         nums[second] = temp;
//     }


//     public static void main(String[] args) {
//         int nums[] = {7, 8, 9, 10};
//         System.out.println(firstMissingPositive(nums));
//     }
// }





// public class Hello{
//     public static void main(String[] args) {
//         Runnable obj1 = ()->{
//             for (int i=0 ; i <5 ; i++){
//                 System.out.println("Hi");
//                 try {Thread.sleep(10);} catch (InterruptedException e) {e.printStackTrace();}
//             }
//         };

//         Runnable obj2 = ()->{
//             for (int i=0 ; i <5 ; i++){
//                 System.out.println("Hello");
//                 try {Thread.sleep(10);} catch (InterruptedException e) {e.printStackTrace();}
//             }
//         };

//     Thread t1 = new Thread(obj1);
//     Thread t2 = new Thread(obj2);
//     t1.start();
//     t2.start();
//     }
// }








//interface A {
//     int add(int i , int j);
// }

// public class Hello{
//     public static void main(String[] args) {
//         A obj = (i,j) -> i+j;

//         int result = obj.add(5,7);
//         System.out.println(result);
//     }

// }



//  class calculator
//     {
//         int a ;

//         public int add (int n1 , int n2)
//      {

//         int r = n1 + n2;
//         System.out.println("xyz");
//         return r;
//      }
//         public int add (int n1 , int n2 , int n3)
//    {
//          return n1 + n2 + n3;
//    }
//          public double add (double n1 , int n2)
//          {
//             return n1+n2;
//          }
//     }

//  class Computer
//  {
//     public void Playmusic()
//     {

//         System.out.println("Playing Music");

//     }

//     public String GetMeApen (int cost)
//     {
//         if (cost >=10)
//         return "Pen";

//         else
//         return "breoke ahh nigga";
//     }
//  }

// class students
// {
//    int rollno ;
//    String name ;
//    int marks ;

// }



// class Hello
// {
//     public static void main (String[] args)
//     {


//       int nums [][] = new int[3][3];

//       {



//       for (int i =0 ; i<nums.length; i++)
//       {
//          for (int j = 0 ; j<nums[i].length; j++)
//          {
//           nums[i][j]=  (int)(Math.random()*100);
//          }
//       }

//       for (int n[] : nums)
//       {
//          for (int m:n )
//          {
//             System.out.print(m +" ");
//          }
//          System.out.println();
//       }
//     }

//     for (int i=0 ; i<nums.length ; i++)
//     {
//       for(int j=0 ; j<nums.length ; j++)
//       {
//           nums[i][j]=  nums[i][j] * nums[i][j];

//           System.out.print(nums[i][j]);
//       }System.out.println(" ");
//     }
// }
// }


// class Mobile
// {
//    String Brand;
//    int Price;
//    static String Name;

//    public void show()
//    {
//       System.out.println( Brand+ ":" + Price + ":" + Name);
//    }
// }

// class Human
// {
//    private String Name;
//    private int Age;


// public String getName()
//    {
//       return Name;
//    }

//    public void setName(String name)
//    {
//       this.Name = name;
//    }

//    public int getAge()
//    {
//       return Age;
//    }

//    public void setAge(int age)
//    {
//       this.Age = age;
//    }



// enum laptop {
//     MacBook(2000) , Victus(1500) , Ideapad(1800), vivobook(1400);

//     private int price;
//     laptop(int price) {
//         this.price = price;
//     }
//     private laptop(){
//         price = 500;
//     }

//     public int getPrice() {
//         return price;
//     }
//     public void setPrice(int price) {
//         this.price = price;
//     }
// }

// public class Hello{
//     public static void main(String[] args) {
//         for(laptop lap : laptop.values()){
//             System.out.println(lap + " : " + lap.getPrice());
//         }
//     }
//  }























