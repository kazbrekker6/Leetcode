class Solution {
    public int countPyramids(int[][] grid) {
        int result = countInvertedPyramid(grid);

        for (int i = 0, j = grid.length - 1; i < j; i++, j--) {
            int[] tmp = grid[i];
            grid[i] = grid[j];
            grid[j] = tmp;
        }

        result += countInvertedPyramid(grid);
        return result;
    }

    private int countInvertedPyramid(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[][] dp = new int[m][n];
        int result = 0;

        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                if (grid[i][j] == 1) dp[i][j] = 1;

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n - 1; j++) {
                if (grid[i][j] == 1) {
                    dp[i][j] = Math.min(dp[i-1][j-1],
                               Math.min(dp[i-1][j], dp[i-1][j+1])) + 1;
                    result += dp[i][j] - 1;
                }
            }
        }
        return result;
    }
}   