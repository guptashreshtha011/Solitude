// mastery over loops and function is prerequsit for recursion
// loop and recursion are siblings 
// it is like a function repediadely  calling it self
// just like factorils where to find factorial we multiply  n with factorial of n-1 
// it is a method of solving a computational problem where the solution depends on the solution to the smmaller instance of the same problem 
// during application of recursion we should also know about the base case that in factorial of 0 is 1 
// in this we go from top to bottom ( towards base case)
// after that we combine solution from bottom to top
/// in every recursion call we go through 3 steps 1. base case  2. the implementation 3. recursive call 

public class hello {
    public static void revPri(int n){
        if(n == 1){
            System.out.println(1);
            return;
        }
        System.out.println(n);
        revPri(n-1);
    }
    // call stack (decreasing order)
    // it is a stack that stores function call 
    // at bottom we have main then revPri with parameter n then again in the call we have revPri with n-1 as parameter and  process repeates 
    // stack overflow 
    // at every level of call stack some parameter are stored 
    // so stack overflow happens when all the s[ace in memory is used due to too many calls usually happes due to rookie mistack because of not having base call
    public static void Pri(int m){
        if(m == 1){
            System.out.println(1);
            return;
        }
        Pri(m-1);
        System.out.println(m);
        

    }
    // factorial
    public static int fact(int l){
        if( l == 0){
            return 1;
        }
        return l *fact(l-1) ;
    }
    // sum of first n natural no.
    public static int NatSum(int x){
        if( x == 1){
            return 1;
        }
        return x + NatSum( x -1 );
    }
    // fibonacci
    public static int printfibo(int n){
        if (n == 1){
            return 0;
        }
        else if( n == 2){
            return 1;
        }
        return printfibo(n-1) + printfibo(n-2) ;
    }
    public static boolean isSorted( int arr[] , int i){
        if ( i == arr.length -1) {
            return true;
        }
        if( arr[i] > arr[i+1]){
            return false;
        }
        return isSorted(arr , i+1);
    }

    
    public static void main(String args[]){
        // print no. from n to 1 
        int n = 12;
       // revPri(n);

        // print no. from 1 to n
        int m = 5;
        //Pri(m);

        // print factorial
        int l = 4;
        int out = fact(l);
       // System.out.println(out);

        // sum of first n natural no. 
        int  x = 3;
        int res = NatSum(x);
        //System.out.println(res);
        
        //  print nth fibonacci 
        int y = 5;
       // System.out.println(printfibo(y));

        // check if given array is sorted or not
        int arr[] = {1,2,3,4,5};
        System.out.println(isSorted(arr , 0));

    }
}
