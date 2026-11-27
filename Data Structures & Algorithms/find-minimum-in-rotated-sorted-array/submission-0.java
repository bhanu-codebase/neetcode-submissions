class Solution {
    public int findMin(int[] nums) {
        int l = 0;
        int r = nums.length - 1;
        int ans = Integer.MAX_VALUE;

        while(l <= r){
            if(nums[l] <= nums[r]){
                ans = Math.min(ans, nums[l]);
                break;
            }

            int mid = l + (r - l) / 2;

            if(nums[l] <= nums[mid]){
                ans = Math.min(nums[l], ans);
                l = mid + 1;
            }
            // else if(nums[mid] < nums[r]){
            else{
                ans = Math.min(ans, nums[mid]);
                r = mid - 1;
            }
        }

        return ans;
    }
}
// 3 4 5 6 1 2
//       l m r