class Solution {
    public int search(int[] nums, int target) {
        int l = 0; 
        int r = nums.length-1;

        while(l <= r){
            int mid = l + (r - l) / 2;
            if(nums[mid] == target){
                return mid;
            }
            else if(nums[l] <= nums[mid]){ // left sorted array
                if(target <= nums[mid] && target >= nums[l]){ // target outside array
                    r = mid - 1;
                }
                else{ // target inside array
                    l = mid + 1;
                }
            }
            else{
                if(target >= nums[mid] && target <= nums[r]){
                    l = mid + 1;
                }
                else{
                    r = mid - 1;
                }
            }
        }
        return -1;
    }
}
// 4 5 6 7 0 1 2 
// l     m l  m  r
// 3 4 5 6 1 2 
// l   m l  m  r
// 