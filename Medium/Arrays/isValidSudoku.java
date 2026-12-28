package Medium.Arrays;
public class isValidSudoku {
  class Solution {
    public boolean isValidSudoku(char[][] board) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                char digit = board[i][j];
                if (digit != '.') {
                    if (!check(board, digit, i, j)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static boolean check(char[][] board, char digit, int row, int col) {

        for (int i = 0; i < 9; i++) {
            if (i != col && board[row][i] == digit)
                return false;
            if (i != row && board[i][col] == digit)
                return false;

        }
        int sr = (row / 3) * 3;
        int sc = (col / 3) * 3;
        for (int i = sr; i < sr + 3; i++) {
            for (int j = sc; j < sc + 3; j++) {
                if ((i != row || j != col) && board[i][j] == digit) {

                    return false;
                }
            }
        }

        return true;

    }
}
}
