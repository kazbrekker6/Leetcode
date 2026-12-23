class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];
        Arrays.fill(last, -1);
        long ans = 0, cur = 0;
        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            cur += i - last[c]; // appeal of all substrings ending at i
            ans += cur;
            last[c] = i;
        }
        return ans;
    }
}