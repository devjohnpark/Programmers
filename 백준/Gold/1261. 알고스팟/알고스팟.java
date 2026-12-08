import java.io.*;
import java.util.*;

public class Main {
    static int[] dx = {-1, 1, 0, 0};
    static int[] dy = {0, 0, -1, 1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int m = Integer.parseInt(st.nextToken());
        int n = Integer.parseInt(st.nextToken());

        int[][] map = new int[n][m];
        for (int i = 0; i < n; i++) {
            String line = br.readLine();
            for (int j = 0; j < m; j++) {
                map[i][j] = line.charAt(j) - '0';
            }
        }

        boolean[][] visited = new boolean[n][m];
        Deque<int[]> dq = new ArrayDeque<>();
        dq.offerFirst(new int[]{0, 0, 0}); // {x, y, 부순 벽 수}

        while (!dq.isEmpty()) {
            int[] cur = dq.pollFirst();
            int x = cur[0], y = cur[1], cost = cur[2];

            if (visited[x][y]) continue;   // 이미 더 싼 비용으로 확정된 칸
            visited[x][y] = true;          // 꺼낼 때 확정

            if (x == n - 1 && y == m - 1) {
                System.out.println(cost);  // 처음 꺼낸 순간이 최소 비용
                return;
            }

            for (int i = 0; i < 4; i++) {
                int nx = x + dx[i];
                int ny = y + dy[i];
                if (nx < 0 || nx >= n || ny < 0 || ny >= m) continue;
                if (visited[nx][ny]) continue;
                
                // 최단거리 비용인 0부터 탐색
                if (map[nx][ny] == 0) {
                    dq.offerFirst(new int[]{nx, ny, cost});
                } else {
                    dq.offerLast(new int[]{nx, ny, cost + 1});
                }
            }
        }
    }
}