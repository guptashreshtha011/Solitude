public class mid {
    public static void quickSort(int arr[] , int low , int high){
        if(low >= high){
            return;
        }
        int pidx = partition(arr,low , high); // pivot index
        quickSort(arr , low , pidx-1); // left
        quickSort(arr ,pidx +1 , high ); // right

    }
    public static  int partition(int arr[] , int low , int high){
        int pivot = arr[high];
        int i = low -1; // make place for element smaller than pivot
        for( int j =low ; j< high ; j++){
            if(arr[j] < pivot){
                i++;
                // swap;
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }
        i++;
                // swap; to put pivot at mid 
        int temp = pivot;
        arr[high] = arr[i];
        arr[i] = temp;
        return i;

    }
        public static void printArr(int arr[]){
        for (int i = 0 ; i< arr.length ; i++){
            System.out.print(arr[i] +" ");
        }
    }
    public static void main(String args[]){
        // Quick sort
        // use when we do not have space of n 
        // time complexity  nlogn best and worst n2
        // space  is o(1)

        // it works on pivot and partion approact same a DAC
        // step1 choose a pivot (a centor point around which things rotate)
        // like if i choose 5 as pivot then we have to sort  things smaller than 5 one one side and greater than 5 on other side 
        //  we usually take last element as pivot
        int arr[] = {6,3,9,8,2,5};
        quickSort(arr, 0, arr.length-1);
        printArr(arr);

        // in step 2 we part like 2 part of array around pivot
        // now quick sort is called for left and right part individually
        // thhen we hit base case 
        // how the sort happens we create a iterator with -1 and use temp and look for element smaller the pivot then put that at 0 index 
        //  and the element previously at zero let's sy in this case is 6 will be put at the location of 3 as we will get 3 smallor than pivot (5) if we choose 5
        //  if we repet this for all element we get pivot at last and all the lement 1st few will be smaller than pivot and mid once will be greater the last will be pivot
        // with next swap pivot will come in mid 


        // worst case of quick sort
        // it occurs when pivot is the smallest or the largest element
        // example  arr[] ={ 1,2,3,4,5};
        // here the partition will have complexity n2
        // in accending order the pivot element is the largest
        // it is an interview question

    }
}
