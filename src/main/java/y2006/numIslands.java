package y2006;

public class numIslands {
    public int numIslands(char[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int count = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == '1') {
                    count++;
                    visit(grid, i, j);
                }
            }
        }
        return count;
    }

    private void visit(char[][] grid, int i, int j) {
        if (i < 0 || i >= grid.length || j < 0 || j >= grid[0].length) {
            return;
        }
        if (grid[i][j] == '0') {
            return;
        }
        grid[i][j] = '0';
        visit(grid, i + 1, j);
        visit(grid, i, j + 1);
        visit(grid, i - 1, j);
        visit(grid, i, j - 1);
    }

    public static void main(String[] args) {
        numIslands numIslands = new numIslands();
        System.out.println(numIslands.numIslands(new char[][]{
                {'1', '1', '0', '0', '0'},
                {'1', '1', '0', '0', '0'},
                {'0', '0', '1', '0', '0'},
                {'0', '0', '0', '1', '1'}
        }));
        System.out.println(numIslands.numIslands(new char[][]{
                {'1', '1', '0', '0', '0'},
                {'1', '1', '1', '0', '0'},
                {'0', '0', '1', '1', '0'},
                {'0', '0', '0', '1', '1'}
        }));
        System.out.println(numIslands.numIslands(new char[][]{
                {'1', '1', '0', '0', '0'},
                {'1', '1', '0', '0', '0'},
                {'0', '0', '0', '0', '0'},
                {'0', '0', '0', '1', '1'}
        }));
        System.out.println(numIslands.numIslands(new char[][]{
                {'1', '1', '0', '1', '1'},
                {'1', '1', '0', '1', '0'},
                {'0', '0', '1', '0', '0'},
                {'1', '1', '0', '1', '1'}
        }));
    }
}
