public class test {
    public static int Search(int arr[] , int target , int low , int high){
        if(low > high){
            return -1; // when target does not exists
        }

        int mid = low + (high - low )/2 ;
        if(arr[mid] == target){
            return mid;
        }
        // mid on line 1 ( i.e mide is present on the part that was after pivot before rotation)
        if(arr[low] < arr[mid] ){
            // case a: search left of mid : i.e left side of line 1
            if(arr[low] <= target && target <= arr[mid]){
                return Search(arr , target , low , mid-1);

            }
            // case b: search righ of mid  : i.e right side of mid and line 2
            else{
                return Search(arr , target , mid+1 , high);
            }

        }
        // mid on line 2
        else{
            if(arr[mid] <= target && target <= arr[high]){
                return Search(arr , target , mid+1 , high);
            }
            else{
                return Search(arr , target , low , mid-1);
            }

        }
    }
    public static void main(String args[]){
        // Search in roarted sorted array

        // input : sorted , rotated array with distinct no. 
        //(in ascending order ) it is rotated at a pivot point . find the index of given element

        int arr[] = {4,5,6,7,0,1,2};
        //  so thsi array is rotated around 2 because all element after 2 are put at front
        int target = 0; // index = 4;
        // to solve this we will use a modified binary search
        // hey gpt add a grap and diagram here in the notes part
    }
}
