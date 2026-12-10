package problems4;
import java.util.*;

public class DetectCyclesIn2DGrid {
	public boolean containsCycle(char[][] grid) {
        int m = grid.length, n = grid[0].length;
        boolean[][] vis = new boolean[m][n];
        int[][] d = {{1,0},{-1,0},{0,1},{0,-1}};

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (vis[i][j]) continue;

                Deque<int[]> q = new ArrayDeque<>();
                q.offer(new int[]{i, j, -1, -1});   // r, c, parentR, parentC
                vis[i][j] = true;

                while (!q.isEmpty()) {
                    int[] cur = q.poll();
                    int r = cur[0], c = cur[1], pr = cur[2], pc = cur[3];

                    for (int[] x : d) {
                        int nr = r + x[0], nc = c + x[1];
                        if (nr < 0 || nc < 0 || nr >= m || nc >= n) continue;
                        if (grid[nr][nc] != grid[r][c]) continue;
                        if (nr == pr && nc == pc) continue;   // skip the edge back to parent

                        if (vis[nr][nc]) return true;         // reached via another path -> cycle

                        vis[nr][nc] = true;                   // mark on enqueue
                        q.offer(new int[]{nr, nc, r, c});
                    }
                }
            }
        }
        return false;    
    }
}
