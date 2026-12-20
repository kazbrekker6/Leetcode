class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long sum = 0;
        Deque<Integer> q = new ArrayDeque<>();
        // Add max contributions
        q.add(-1);
        for (int i = 0; i <= n; i++) {
            while (q.peekLast() != -1 && (i == n || nums[q.peekLast()] <= nums[i])) {
                int cur = q.removeLast(), left = q.peekLast();
                sum += (long) (cur - left) * (i - cur) * nums[cur];
            }
            q.add(i);
        }
        // Subtract min contributions
        q.clear();
        q.add(-1);
        for (int i = 0; i <= n; i++) {
            while (q.peekLast() != -1 && (i == n || nums[q.peekLast()] >= nums[i])) {
                int cur = q.removeLast(), left = q.peekLast();
                sum -= (long) (cur - left) * (i - cur) * nums[cur];
            }
            q.add(i);
        }
        return sum;
    }
}