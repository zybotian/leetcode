package y2006;

public class searchword {

    public boolean exist(char[][] board, String word) {
        int rows = board.length;
        int cols = board[0].length;
        boolean[][] visited = new boolean[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (exist(board, i, j, word, 0, visited)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean exist(char[][] board, int i, int j, String word, int index, boolean[][] visited) {
        if (i < 0 || i >= board.length || j < 0 || j >= board[0].length || visited[i][j]) {
            return false;
        }
        if (board[i][j] != word.charAt(index)) {
            return false;
        }
        if (index == word.length() - 1) {
            return true;
        }

        int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};

        visited[i][j] = true;
        for (int[] direction : directions) {
            if (exist(board, i + direction[0], j + direction[1], word, index + 1, visited)) {
                return true;
            }
        }
        visited[i][j] = false;
        return false;
    }

    public static void main(String[] args) {
        searchword searchword = new searchword();
        char[][] board = {{'A', 'B', 'C', 'E'}, {'S', 'F', 'C', 'S'}, {'A', 'D', 'E', 'E'}};
        System.out.println(searchword.exist(board, "ABCCED"));
        System.out.println(searchword.exist(board, "SEE"));
        System.out.println(searchword.exist(board, "ABCB"));
        System.out.println(searchword.exist(board, "ABCCED"));
        System.out.println(searchword.exist(board, "CSEE"));
        System.out.println(searchword.exist(board, "AB"));
    }
}
