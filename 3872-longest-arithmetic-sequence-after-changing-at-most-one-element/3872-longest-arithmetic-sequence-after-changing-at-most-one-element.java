class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] left = new int[n], right = new int[n];
        Arrays.fill(left, 2);
        Arrays.fill(right, 2);
        left[0] = 1;
        right[n - 1] = 1;

        for (int i = 2; i < n; i++)
            if (nums[i] - nums[i-1] == nums[i-1] - nums[i-2])
                left[i] = left[i-1] + 1;

        for (int i = n - 3; i >= 0; i--)
            if (nums[i+1] - nums[i] == nums[i+2] - nums[i+1])
                right[i] = right[i+1] + 1;

        int ans = 3;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, Math.max(left[i], right[i]));
            // replace nums[i] to extend the run ending at i-1
            if (i > 0) ans = Math.max(ans, left[i-1] + 1);
            // replace nums[i] to extend the run starting at i+1
            if (i < n - 1) ans = Math.max(ans, right[i+1] + 1);
            // bridge both sides
            if (i > 0 && i < n - 1 && (nums[i+1] - nums[i-1]) % 2 == 0) {
                int d = (nums[i+1] - nums[i-1]) / 2;
                int l = (i > 1 && nums[i-1] - nums[i-2] == d) ? left[i-1] : 1;
                int r = (i < n-2 && nums[i+2] - nums[i+1] == d) ? right[i+1] : 1;
                ans = Math.max(ans, l + r + 1);
            }
        }
        return ans;
    }
}   