class Solution {
    public int minimumAverageDifference(int[] nums) {
        long sum = 0;
        int n = nums.length;
        for(int i = 0; i < n; i++){
            sum += nums[i];
        }

        long ls = 0;
        long rs = 0;

        int result = Integer.MAX_VALUE;
        int index = -1;

        for(int i = 0; i < n; i++){
            ls += nums[i];
            rs = sum - ls;

            int n1 = i + 1;
            int n2 = n - n1;

            long left_avg = ls/n1;
            long right_avg = (i== n-1) ? 0 : rs/n2;

            int diff = (int)Math.abs(left_avg - right_avg);

            if(result > diff){
                result = diff;
                index = i;
            }
        }
        return index;
    }
}