package Medium.Arrays;
 
public class setMatrixZeros {
      public void setZeroes(int[][] grid) {
        int n = grid.length, m = grid[0].length;
        var rows = new boolean[n];
        var cols = new boolean[m];
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < m; ++j) {
                if (grid[i][j] == 0) {
                    rows[i] = true;
                    cols[j] = true;
                }
            }
        }
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < m; ++j) {
                if (rows[i] || cols[j])
                    grid[i][j] = 0;
            }
        }
    }
}
