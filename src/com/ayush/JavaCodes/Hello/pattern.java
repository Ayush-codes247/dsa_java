package com.ayush.JavaCodes.Hello;
/*  Method to solve pattern problems ->
STEP-1 : Identify the number of rows , the outer for loop whie run that many times
STEP-2 : Identify the number of colums each row has , the inner for loop will run that many times
STEP-3 : Find the relation for element at each(row,col)*/

public class pattern {
    public static void main(String[] args) {
        // pattern1(4);
        // pattern2(4);
        pattern3(5);
        // pattern4(5);
        // pattern5(5);
        // pattern6(5);
        // pattern8(4);
        // pattern9(4);
    }

    static void pattern1 (int n){
        for(int row = 1; row<=n ; row ++){
            //for every row , create column elements
            for(int col = 1; col<=row ; col++){
                System.out.print("* ");
            }
            //Create new line after column is finished
            System.out.println();
        }
    }


    static void pattern2 (int n){
        for(int row = 1; row<=n ; row ++){
            //for every row , create column elements
            for(int col = 1; col<=n ; col++){
                System.out.print("* ");
            }
            //Create new line after column is finished
            System.out.println();
        }
    }

    static void pattern3 (int n){
        for(int row = 1; row<=n ; row ++){
            //for every row , create column elements
            for(int col = 1; col<= n - row + 1 ; col++){
                System.out.print("* ");
            }
            //Create new line after column is finished
            System.out.println();
        }
    }

    static void pattern4 (int n){
        for(int row = 1; row<=2*n - 1; row ++){
            //for every row , create column elements
            int colsInRow = row > n ? 2*n - row : row;
            for(int col = 1; col <= colsInRow ; col++){
                System.out.print("* ");
            }
            //Create new line after column is finished
            System.out.println();
        }
    }

    static void pattern5 (int n){
        for(int row = 1; row<=2*n - 1; row ++){
            //for every row , create column elements
            int colsInRow = row > n ? 2*n - row : row;

            int noOfSpaces = n - colsInRow;
            for(int spaces = 1; spaces <=noOfSpaces ; spaces++){
                System.out.print(" ");
            }

            for(int col = 1; col <= colsInRow ; col++){
                System.out.print("* ");
            }
            //Create new line after column is finished
            System.out.println();
        }
    }

    static void pattern6(int n){
        for(int row = 1; row <=n ; row ++){
            for(int spaces = 1; spaces <= n- row ; spaces++){
                System.out.print("  ");
            }

            for(int col = row ; col>= 1 ; col --){
                System.out.print(col + " ");
            }

            for(int col = 2; col<=row ; col++){
                System.out.print(col + " ");
            }

            System.out.println();
        }
    }

    static void pattern7(int n){
        for(int row = 1; row <=2*n ; row ++){

            int colsInRow = row > n ? 2*n - row : row;
            for(int spaces = 1; spaces <= n- colsInRow ; spaces++){
                System.out.print("  ");
            }

            for(int col = colsInRow ; col>= 1 ; col --){
                System.out.print(col + " ");
            }

            for(int col = 2; col<=colsInRow ; col++){
                System.out.print(col + " ");
            }

            System.out.println();
        }
    }

    static void pattern8(int n){
        int originalN = n ;
        n = 2*n;
        for(int row = 0; row <= n ; row ++ ){
            for(int col = 0 ; col <=n  ; col ++){
                int atEveryIndex = originalN - Math.min(Math.min(row,col) , Math.min(n - col , n - row)) ;
                System.out.print(atEveryIndex + " ");
            }
            System.out.println();
        }
    }

    static void pattern9(int n){
        for(int row = 1 ; row <= n ; row++){
            for(int spaces = 1 ; spaces<= n - row ; spaces++ ){
                System.out.print(" ");
            }
            for(int col = 1; col <= row ; col++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
