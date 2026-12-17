import java.util.*;

public class FloydPrint {
    static final long INF = Long.MAX_VALUE / 4;

    public static void floydWarshall(int n, long[][] dist, int[][] next) {
        // Khởi tạo ma trận next dựa trên ma trận trọng số ban đầu dist
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) {
                    dist[i][j] = 0;
                    next[i][j] = i;
                } else if (dist[i][j] < INF) {
                    next[i][j] = j;
                } else {
                    next[i][j] = -1;
                }
            }
        }

        // Thuật toán Floyd-Warshall
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                if (dist[i][k] == INF) continue;
                for (int j = 0; j < n; j++) {
                    if (dist[k][j] == INF) continue;
                    long newDist = dist[i][k] + dist[k][j];
                    if (newDist < dist[i][j]) {
                        dist[i][j] = newDist;
                        next[i][j] = next[i][k];
                    }
                }
            }
        }
    }

    public static List<Integer> getPath(int u, int v, int[][] next) {
        List<Integer> path = new ArrayList<>();
        if (u < 0 || v < 0 || u >= next.length || v >= next.length || next[u][v] == -1) {
            return path; // Không có đường đi
        }

        int curr = u;
        path.add(curr);
        while (curr != v) {
            curr = next[curr][v];
            if (curr == -1) {
                return new ArrayList<>(); // Phòng trường hợp đồ thị có chu trình âm
            }
            path.add(curr);
        }
        return path;
    }

    public static void main(String[] args) {
        int n = 4;
        long[][] dist = new long[n][n];
        int[][] next = new int[n][n];


        for (int i = 0; i < n; i++) {
            Arrays.fill(dist[i], INF);
            dist[i][i] = 0;
        }


        dist[0][1] = 5;
        dist[0][3] = 10;
        dist[1][2] = 3;
        dist[2][3] = 1;


        floydWarshall(n, dist, next);


        int[][] queries = {
                {0, 3},
                {0, 2},
                {2, 0},
                {1, 1}
        };

        for (int[] q : queries) {
            int u = q[0];
            int v = q[1];
            List<Integer> path = getPath(u, v, next);

            if (path.isEmpty() || dist[u][v] >= INF) {
                System.out.printf("Từ %d đến %d: Không có đường đi%n", u, v);
            } else {
                System.out.printf("Từ %d đến %d: độ dài = %d, đường đi = %s%n",
                        u, v, dist[u][v], path);
            }
        }
    }
}