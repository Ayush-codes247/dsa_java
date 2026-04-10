package com.ayush.JavaCodes.GeeksForGeeks;
// Write a program to build a * pyramid.
// Write a program to find sum of even indexes of fibonacci series
// Write a program to print pascal's triangle

// public class gfg{
//     static void pattern(int n){
//         for (int i =0 ; i<=n ; i++){

//             for(int j =0 ; j<= n-i ; j++){
//                 System.out.print(" ");
//             }
//             for(int j = 0 ; j<=i ; j++){
//                 if(i%2 !=0)
//                 break;

//                 System.out.print(" * ");
//             }
//             if(i%2 !=0)
//                 System.out.print("");


//             System.out.println();
//         }
//     }
//     public static void main(String[] args) {
//         int n = 4;
//         pattern(n);
//     }
// }


// public class gfg{
//     static int fibEvenSum(int N){
//         if (N<=0)
//             return 0;

//             int fib[]= new int[2*N+1];
//             fib[0]=0;
//             fib[1]=1;
//             int sum=0;
//             for(int j=2 ; j<(2*N +1) ; j++){
//                 fib[j]= fib[j-1]+ fib[j-2];
//                 if(j%2==0){
//                     sum +=fib[j];
//                 }
//             }
//             return sum;
//         }
//         public static void main(String[] args) {
//             int N=11;
//             System.out.println("Even indices sum of fibonacci series till " + N + " is : " + fibEvenSum(N) );
//         }
//     }

public class gfg{
    //method 1
    public int factorial(int a){
        if(a==0){
            return 1;
        }
        else{
            return a*factorial(a-1);
        }
    }
    //method 2
    public static void main(String[] args) {
//        int N= 4;
//        int row,col;
//        gfg g = new gfg();
//
//        for(row = 0 ; row<=N ; row++){
//            for (col=0 ; col<=N-row ; col++){
//                System.out.print(" ");
//            }
//            for(col=0 ; col<=row ; col++){
//                System.out.print(" " + g.factorial(row)/(g.factorial(row-col)*g.factorial(col)) );
//            }
//            System.out.println();
//        }
//
//        int sum = 1 << (N-1) ;
//        System.out.println(sum);

        String x = "Ayush";
        String y = "Shrey";
        swap(x,y);

        System.out.println(x + " " + y);
    }

    static void swap(String x, String y){
        String temp = x;
        x = y;
        y = temp;
    }
}




