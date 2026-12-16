class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int prevLen = 0;
        int result = 1;

        int i = 0;
        while (i < n) {
            int j = i;
            while(j + 1 < n && nums[j] <= nums[j+1]){
                j++;
            }
            int currLen = j - i + 1;

            int extendedLen = Math.min(currLen + 1, n);
            result = Math.max(result , extendedLen);

            if(i >= 2){
                boolean canMergeFromLeft = nums[i - 2] <= nums[i];
                boolean canMergeFromRight = false;

                if(i + 1 < n){
                    canMergeFromRight = nums[i - 1] <= nums[i + 1];
                }

                if(canMergeFromLeft || canMergeFromRight){
                    int mergedLen = prevLen + currLen;
                    result = Math.max(result, mergedLen);
                }
            }
            prevLen = currLen;
            i = j + 1;
        }
        return result;
    }
}