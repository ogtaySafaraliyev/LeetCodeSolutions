package problems4;
import java.util.*;

public class ShortestPathVisitingAllNodes {
    public int shortestPathLength(int[][] graph) {
        int n = graph.length, full = (1 << n) - 1;
        boolean[][] seen = new boolean[n][1 << n];
        Queue<int[]> q = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            q.add(new int[] { i, 1 << i });
            seen[i][1 << i] = true;
        }

        for (int steps = 0; !q.isEmpty(); steps++) {
            for (int size = q.size(); size > 0; size--) {
                int[] cur = q.poll();
                if (cur[1] == full)
                    return steps;

                for (int next : graph[cur[0]]) {
                    int mask = cur[1] | (1 << next);
                    if (!seen[next][mask]) {
                        seen[next][mask] = true;
                        q.add(new int[] { next, mask });
                    }
                }
            }
        }
        return -1;
    }
}
