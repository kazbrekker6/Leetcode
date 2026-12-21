class Solution {
    private String s1, s2;
    private int n, m;
    private final Set<Long> failed = new HashSet<>();

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1; this.s2 = s2;
        n = s1.length(); m = s2.length();
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n && j == m) return diff == 0;
        long key = ((long) i * 41 + j) * 40001L + (diff + 20000);
        if (failed.contains(key)) return false;

        // Read 1–3 digits from s1 or s2
        for (int k = i; k < Math.min(i + 3, n) && Character.isDigit(s1.charAt(k)); k++) {
            int num = 0;
            for (int t = i; t <= k; t++) num = num * 10 + (s1.charAt(t) - '0');
            if (dfs(k + 1, j, diff + num)) return true;
        }
        for (int k = j; k < Math.min(j + 3, m) && Character.isDigit(s2.charAt(k)); k++) {
            int num = 0;
            for (int t = j; t <= k; t++) num = num * 10 + (s2.charAt(t) - '0');
            if (dfs(i, k + 1, diff - num)) return true;
        }
        // Fill unknown chars with letters from whichever side is behind
        if (i < n && Character.isLetter(s1.charAt(i)) && diff < 0 && dfs(i + 1, j, diff + 1)) return true;
        if (j < m && Character.isLetter(s2.charAt(j)) && diff > 0 && dfs(i, j + 1, diff - 1)) return true;
        // Both at letters with zero diff: must match
        if (i < n && j < m && diff == 0 && s1.charAt(i) == s2.charAt(j)
                && dfs(i + 1, j + 1, 0)) return true;

        failed.add(key);
        return false;
    }
}   