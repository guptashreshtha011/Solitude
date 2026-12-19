public class hello {
    public static void changeArr(int arr[] , int i , int val){
        // base  case
        if(i == arr.length){
            return;
        }

        // recursion
        arr[i] = val; // it puts value 5 , 6 , 7 , 8 , 9 at the array index 0 , 1 , 2 , 3 , 4 
        changeArr(arr , i+ 1 , val + 1);  // after these calls return backtracking happens 
        arr[i] = arr[i] - 2;  // backtracking  it make the array from 5,6,7,8,9 to 3,4,5,6,7

    }
    public static void printArr(int arr[]){
        for(int i = 0 ; i< arr.length ; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println(" ");
    }
    // print subset
    public static void findSubset(String str , String ans , int i){
        // base case 
        if( i == str.length()){
            if(ans.length() == 0){
                System.out.println("null");
            }
            else{
            System.out.println(ans);
            }
            return;
        }


        //recursion
        // yes choice of character 
        findSubset(str ,ans + str.charAt(i)  , i+1);
        // no  choice of character 
        findSubset(str , ans , i + 1);
    }
    public static void findPermutation(String str , String ans){
        // base case
        if(str.length() == 0){
            System.out.println(ans);
            return;
        }

        // recursion
        for(int i = 0 ; i< str.length() ; i++){

            char curr = str.charAt(i);
            String st = str.substring(0 , i) + str.substring(i + 1 );
            findPermutation(st, ans+curr);
        }
    }

    public static void main(String args[]){
        // backtracking intro
        // suppose we are solving a problem and we get stuck then we retrace and get back to previous step to correct or analyse our mistake to make 
        // our decision more concrete that going back part is called backtracking
        //
        // types of backtracking
        // decision
        // optimzation
        // enumeration

        // backtacking - arrays
        int arr[] = new int[5];
        changeArr(arr , 0 , 5);
       // printArr(arr);
        // construct a call stack here


        // find subsets
        String str = "abc";
      //  findSubset(str, "", 0);
        // construct a recursive tree



        // find permutations total no of ways wecan arrange like if there a 3 element then 3! is the no of ways wee can arrange them 
        String stb = "abc";
        findPermutation(stb, "");



    }
    
}
