class Solution {
    public int search(int[] arr, int target) {
        int left = 0;
        int right = arr.length-1;

        while(left <= right){
            int mid = left + (right-left)/2;

            if(arr[mid] == target){
                return mid;
            }else if (arr[mid] >= arr[left]){
                //left part is sorted
                //check whether target is present in the left part or not
                if(target >= arr[left] && target <= arr[mid]){
                    right = mid-1;
                }else{
                    left = mid+1;
                }
            }else{
                //right part is sorted
                //check whether target is present inside the right part or not.
                if(target > arr[mid] && target <= arr[right]){
                    left = mid+1;
                }else{
                    right = mid-1;
                }
            }
        }
        return -1;
    }
}