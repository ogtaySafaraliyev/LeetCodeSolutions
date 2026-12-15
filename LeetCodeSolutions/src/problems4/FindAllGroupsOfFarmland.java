package problems4;
import java.util.*;

public class FindAllGroupsOfFarmland {
	public int[][] findFarmland(int[][] land) {
        int m = land.length, n = land[0].length;
        int[][] dirs = { { 1, 0 }, { 0, 1 }, { -1, 0 }, { 0, -1 } };
        List<int[]> res = new ArrayList<>();
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                if (land[i][j] == 1) {
                    int r2 = i, c2 = j;
                    Deque<int[]> q = new ArrayDeque<>();
                    q.add(new int[] { i, j });
                    land[i][j] = 0;
                    while (!q.isEmpty()) {
                        int[] cur = q.poll();
                        r2 = Math.max(r2, cur[0]);
                        c2 = Math.max(c2, cur[1]);
                        for (int[] d : dirs) {
                            int x = cur[0] + d[0], y = cur[1] + d[1];
                            if (x >= 0 && y >= 0 && x < m && y < n && land[x][y] == 1) {
                                land[x][y] = 0;
                                q.add(new int[] { x, y });
                            }
                        }
                    }
                    res.add(new int[] { i, j, r2, c2 });
                }
        return res.toArray(new int[0][]);
    }
}
