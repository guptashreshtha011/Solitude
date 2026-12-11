public class hello {
    // to sort both parts 
    public static void mergeSort(int arr[], int low , int high){
        //base case
        if(low >= high){ // here we are checking if low and high have the same value or not if yes then only one element remains hence base case there for 
            // recursion call is complete therefore we return the single element as it is 
            return;
        }
        // step 1 find mid 
        int mid = low + (high - low )/2;
        mergeSort(arr, low, mid); //left
        mergeSort(arr, mid+1, high); //right 
        merge(arr , low , mid , high);


    }
    // to merge  both parts 
    public static void merge(int arr[] , int low , int mid , int high ){
        int temp[] = new int[high - low + 1];
        int i = low; // iterator for left
        int j = mid+1; // iterator for right 
        int k = 0; // iterator for temp array
        while (i <= mid && j <= high){
            if(arr[i] < arr[j]){
                temp[k] = arr[i];
                i++; 
            }else{
                temp[k] = arr[j];
                j++;
                
            }
            k++;
        }
        // for left over element of left part 
        while(i <= mid ){
            temp[k++] = arr[i++];
        }
        // for lrft over element of right part
        while(j <= high){
            temp[k++] = arr[j++];
        }
        for(k = 0, i =low ; k<temp.length  ; k++ , i++){

            arr[i] = temp[k];
        }

    }
    // to print elements 
    public static void printArr(int arr[]){
        for (int i = 0 ; i< arr.length ; i++){
            System.out.print(arr[i] +" ");
        }
    }
    public static void main(String args[]){
        // divide and conqurer
        // it is an algoorithm in which we divide a problem into mini problems 
        // and then solve the mini problem and merge the solution

        //merge sort
        // nlogn time complexity
        // n space complexity 
        // it is kind of depth first 
        
        //aproach 
        // divide - find mid now 2 array of hald size then sort both part if it is still long divide more till we get a least  size to solve 
        // just like single ellement is already sorted 
        // we use low  + (high - low )/2 to prevent formula

        // now after divide 
        // we have to merge sort left part and right part 

        // then we merge left and right to find the whole array 
        // the merege will happen in new array of same size 
        // it use 2 iterator on both array then compare value of both left and right array then add them in new array


        // code 
     int arr[] = {6,3,9,5,2,8};
     mergeSort(arr, 0, arr.length-1);
     printArr(arr);

         
    }
}