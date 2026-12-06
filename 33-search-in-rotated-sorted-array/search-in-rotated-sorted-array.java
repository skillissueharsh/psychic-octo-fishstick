class Solution {
    public int search(int[] arr, int target) {
        int s = 0;
        int e = arr.length-1;

        while(s <= e){
            int mid = s + (e - s) / 2;

            if(target == arr[mid]){
                return mid;
            }
            
            //left sorted array check
            if(arr[s] <= arr[mid]){

                if(target >= arr[s] && target < arr[mid]){

                    e = mid - 1;
                }
                else {
                    s = mid + 1;
                }

            }
            
            //right sorted side check
            if(arr[mid] < arr[e]){
                
                if(target > arr[mid] && target <= arr[e]){
                    s = mid + 1;
                }
                else{ 
                    e = mid - 1;
            }
        }
        }
        return -1;
    }
}

