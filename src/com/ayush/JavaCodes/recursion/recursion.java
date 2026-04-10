package recursion;
/* 
What is recursion?
 Repeated calling of the same function by itself is called recursion.

 Base Condition for recursion : Condition where our recursion will stop making new calls , its a simple if condition.

 All the functions called during recursion are created as a new function and stored in the stack memory accordingly. 
 So every function call take seperate memory space , so if there is no base condition -> function calls will be infinite -> stack memory is filled -> memory of computer will exceed the limit-> stack overflow error
 */

/*
  How does a function call work?
  -> While a function is not finished execting it will remain in the stack 
  -> when a function finishes executing , it comes out of stack and the control is given to the function the called it.
*/


public class recursion {
    public static void main(String[] args) {
        print(5);
        // System.out.println();
        // print2(5);
    }
    static void print(int n){
        if(n==0){
            System.out.println();
            return;
        }
        System.out.print(n + " ");
        print(n-1);
        System.out.print(n +" ");
    }

    static void print2(int n){
        if(n < 1){
            return;
        }

        System.out.print(n + " ");
        print2(n-1);
    }
}
