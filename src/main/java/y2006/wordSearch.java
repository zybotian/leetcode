package y2006;

public class wordSearch {
    public boolean exist(char[][] board, String word) {
        int rows = board.length;
        int cols = board[0].length;
        boolean[][] visited = new boolean[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (search(board, i, j, word, 0, visited)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean search(char[][] board, int i, int j, String word, int index, boolean[][] visited) {
        // 越界
        if (i < 0 || i >= board.length || j < 0 || j >= board[0].length) {
            return false;
        }
        // 访问过了
        if (visited[i][j]) {
            return false;
        }

        // 不相同
        if (board[i][j] != word.charAt(index)) {
            return false;
        }
        if (index == word.length() - 1) {
            return true;
        }
        visited[i][j] = true;
        if (search(board, i + 1, j, word, index + 1, visited)
                || search(board, i - 1, j, word, index + 1, visited)
                || search(board, i, j + 1, word, index + 1, visited)
                || search(board, i, j - 1, word, index + 1, visited)) {
            return true;
        }
        visited[i][j] = false;
        return false;
    }


    public static void main(String[] args) {
        wordSearch wordSearch = new wordSearch();
        char[][] board = {{'A','B','C','E'},{'S','F','C','S'},{'A','D','E','E'}};
        String word = "ABCCED";
        System.out.println(wordSearch.exist(board, word));
        System.out.println(wordSearch.exist(board, "SEE"));
        System.out.println(wordSearch.exist(board, "ABCB"));
        System.out.println(wordSearch.exist(board, "ABCCED"));
    }
}
