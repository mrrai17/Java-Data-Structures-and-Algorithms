package BackTracking;

public class KnightTourQuestion {

    public static boolean helper(int[][] grid, int row, int col, int num){
        int n = grid.length;

        if(grid[row][col] == n * n - 1) return true;

        int i, j;

        i = row - 2;
        j = col + 1;
        if(i >= 0 && j < n && grid[i][j] == num + 1) return helper(grid, i, j, num + 1);

        i = row - 2;
        j = col - 1;
        if(i >= 0 && j >= 0 && grid[i][j] == num + 1) return helper(grid, i, j, num + 1);

        i = row + 2;
        j = col + 1;
        if(i < n && j < n && grid[i][j] == num + 1) return helper(grid, i, j, num + 1);

        i = row + 2;
        j = col - 1;
        if(i < n && j >= 0 && grid[i][j] == num + 1) return helper(grid, i, j, num + 1);

        i = row - 1;
        j = col + 2;
        if(i >= 0 && j < n && grid[i][j] == num + 1) return helper(grid, i, j, num + 1);

        i = row + 1;
        j = col + 2;
        if(i < n && j < n && grid[i][j] == num + 1) return helper(grid, i, j, num + 1);

        i = row + 1;
        j = col - 2;
        if(i < n && j >= 0 && grid[i][j] == num + 1) return helper(grid, i, j, num + 1);

        i = row - 1;
        j = col - 2;
        if(i >= 0 && j >= 0 && grid[i][j] == num + 1) return helper(grid, i, j, num + 1);

        return false;
    }

    public static boolean validPath(int[][] grid){
        if (grid == null || grid.length == 0) return false;
        if(grid[0][0] != 0) return false;
        return helper(grid, 0, 0, 0);
    }
    public static void main(String[] args) {
        int[][] grid = {
                {0,  5, 14,  9, 20},
                {13, 8, 19,  4, 15},
                {18, 1,  6, 21, 10},
                {7, 12, 23, 16,  3},
                {24, 17,  2, 11, 22}
        };


        System.out.println(validPath(grid));

    }
}
