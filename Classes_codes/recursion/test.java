public class test {
    // okay so in tiling problem we have tile of fixed length and bredth eh 2 x 1
    // and we have a surface to fill let's say 2 x n  
    // n is veriable that is length of floor
    // in thius we have to find no. of ways to fill the floor and we can oly put horizontally or vertically
    // and if length is 0 then we consider 1 way of putting  that is no puttine the tile {yeah i know it is bakchodi annd that is also base case}
    // so when we stach vertically we can put one by one 
    // but when we stack horizonatlly then we have to stack 1 more horizontal bellow it   other wise it will cross the boundry
    // while stack hor follow 2 at a time and in vert follow 1 by 1 
    // if we put 1 tile in an n width space then space left to occupy is n -1 
    // but if we put 2 tile(because i expalined in above line) in an n width one then space left to occupy is n -2 
    // that's how we arrive with the bellow condition
    public static int tiling(int n){
        if(n == 0 || n == 1){
            return 1;
        }
        int ver = tiling(n-1);
        int hor = tiling(n-2);

        return ver + hor ;
    }
    // so if we have to remove duplicates what we can do is create  an array of 26 element it 's boolean and 
    // the create a string builder where we add unique elemenmt and once we add and element in the array we make it's container true 
    // remember operator performent on letters  like a - a = 0 and b - a = 1 so we can find the index of the the occuring element by subtracting it from a 
    // and check if it is true or  not
    public static void removeDuplicates(String str , int idx , StringBuilder newStr , boolean map[]){
        if(idx == str.length()){
            System.out.println(newStr);
            return;
        }
        char currChar = str.charAt(idx);
        if(map[currChar - 'a'] == true) {
            removeDuplicates(str, idx+1, newStr, map);
        }else{
            map[currChar - 'a'] = true;
            removeDuplicates(str, idx+1, newStr.append(currChar), map);
        }
    }
    // Friends paring problem 
    // if there is only one guy there is only one way of him being single
    // if n = 2 then 2 ways both single or form a pair 
    // if n = 3 then all three single and 3 pairs ab or bc or ac and the 3rd one single
    // it is a permutation and combination problem 
    public static int friendsPair(int n){
        if(n == 1 || n == 0){
            return 1;
        }
        int fnm1 = friendsPair(n-1);
        int fnm2 = friendsPair(n-2);
        int pairways = (n-1) * fnm2;
        int totalways = fnm1 + pairways;
        return totalways;
    }
    public static void PrintBinaryString(int n , int lastplace , String str) {
        if(n == 0){
            System.out.println(str);
            return;
        }
        PrintBinaryString(n-1, 0, str+"0");
        if(lastplace == 0){
            PrintBinaryString(n-1, 1, str+"1");
        }

        
    }
    public static void main(String args[]){
        // tiling pronlem
        System.out.println(tiling(4));

        // removing duplicates
        String str = "jjaayy";
        removeDuplicates(str, 0, new StringBuilder(""), new boolean[26]);

        // Friends paring problem 
        // it feels like a dum problem 
        // given n friends each one can remain single or can be paired up with some other friend.
        // each friends can be paired only once . find out the total number of ways in which friends can remain single or be paired
        System.out.println(friendsPair(3));

        // binary strings Problem
        // we have to print binary string of size n without consecutive 1's
        PrintBinaryString(3, 0, "");
    }
    
}
