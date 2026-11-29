package y2006;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class NQueens {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> result = new ArrayList<>();
        char[][] board = new char[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }
        backtracking(n, 0, board, result);
        return result;
    }

    private void backtracking(int n, int i, char[][] board, List<List<String>> result) {
        if (i == n) {
            result.add(buildResult(board));
            return;
        }
        for (int j = 0; j < n; j++) {
            if (isValid(board, i, j)) {
                board[i][j] = 'Q';
                backtracking(n, i + 1, board, result);
                board[i][j] = '.';
            }
        }
    }

    private boolean isValid(char[][] board, int i, int j) {
        // 是否同一列：正上方
        for (int k = i - 1; k >= 0; k--) {
            if (board[k][j] == 'Q') {
                return false;
            }
        }
        // 是否同一对角线：左上方
        for (int row = i - 1, col = j - 1; row >= 0 && col >= 0; row--, col--) {
            if (board[row][col] == 'Q') {
                return false;
            }
        }

        // 是否同一反对角线：右上方
        for (int row = i - 1, col = j + 1; row >= 0 && col < board.length; row--, col++) {
            if (board[row][col] == 'Q') {
                return false;
            }
        }

        return true;
    }

    private List<String> buildResult(char[][] board) {
        List<String> result = new ArrayList<>();
        for (char[] row : board) {
            result.add(new String(row));
        }
        return result;
    }


    public static void main(String[] args) {
        NQueens nQueens = new NQueens();
        for (int i = 1; i <= 4; i++) {
            System.out.println(nQueens.solveNQueens(i));
        }
    }
}
