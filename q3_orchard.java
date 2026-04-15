public class Orchard {

    static int rows = 4;
    static int cols = 4;

    // DFS function
    static int dfs(char[][] grid, boolean[][] visited, int i, int j) {
        // boundary + visited + not tree
        if (i < 0 || j < 0 || i >= rows || j >= cols ||
            visited[i][j] || grid[i][j] == 'O') {
            return 0;
        }

        visited[i][j] = true;

        int count = 1;

        // 8 directions
        for (int x = -1; x <= 1; x++) {
            for (int y = -1; y <= 1; y++) {
                count += dfs(grid, visited, i + x, j + y);
            }
        }

        return count;
    }

    public static void main(String[] args) {

        char[][] grid = {
            {'O','T','O','O'},
            {'O','T','O','T'},
            {'T','T','O','T'},
            {'O','T','O','T'}
        };

        boolean[][] visited = new boolean[rows][cols];

        System.out.print("Orchard sizes: ");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == 'T' && !visited[i][j]) {
                    int size = dfs(grid, visited, i, j);
                    System.out.print(size + " ");
                }
            }
        }
    }
}