class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = 0; // max variable name

        // finding max
        for(int a: piles){
            high = Math.max(a, high);
        }

        int ans = high;

        while(low <= high){
            int mid = low + (high - low) / 2;
// k-2
            long hours = 0;

            // calculate total hours
            for(int pile: piles){
                hours += (pile + (long)mid - 1) / mid; // to check this line
            }

            if(hours <= h){
                ans = mid;
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }

        return ans;
    }
}

// 1 2 3 4