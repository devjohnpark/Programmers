import java.io.*;
import java.util.*;

public class Main {
    static LinkedList<int[]>[] adj;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int e = Integer.parseInt(st.nextToken());

        adj = new LinkedList[n + 1];

        for (int i = 1; i <= n; i++) {
            adj[i] = new LinkedList<>();
        }

        // 양방향 그래프 생성
        for (int i = 0; i < e; i++) {
            st = new StringTokenizer(br.readLine());

            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            int c = Integer.parseInt(st.nextToken());

            adj[a].add(new int[]{b, c});
            adj[b].add(new int[]{a, c});
        }

        st = new StringTokenizer(br.readLine());

        int node1 = Integer.parseInt(st.nextToken());
        int node2 = Integer.parseInt(st.nextToken());

        int d1 = shortestPath(1, node1);
        int d2 = shortestPath(1, node2);
        int d3 = shortestPath(node1, node2);
        int d4 = shortestPath(node1, n);
        int d5 = shortestPath(node2, n);

        int path1 = Integer.MAX_VALUE;
        int path2 = Integer.MAX_VALUE;

        // 1 -> node1 -> node2 -> n
        if (d1 != -1 && d3 != -1 && d5 != -1) {
            path1 = d1 + d3 + d5;
        }

        // 1 -> node2 -> node1 -> n
        if (d2 != -1 && d3 != -1 && d4 != -1) {
            path2 = d2 + d3 + d4;
        }

        int result = Math.min(path1, path2);

        System.out.println(result == Integer.MAX_VALUE ? -1 : result);
    }

    static int shortestPath(int start, int end) {
        boolean[] visited = new boolean[adj.length];

        // 누적 가중치가 작은 순서대로 탐색
        Queue<int[]> queue = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[1], b[1])
        );

        // {현재 정점, 누적 가중치}
        queue.offer(new int[]{start, 0});

        while (!queue.isEmpty()) {
            int[] cur = queue.poll();

            int now = cur[0];
            int cost = cur[1];

            // 방문 여부 확인 및 최단거리 확정
            if (visited[now]) continue;
            visited[now] = true;

            // 목적지에 도달하면 최단거리 반환
            if (now == end) {
                return cost;
            }

            for (int[] edge : adj[now]) {
                int next = edge[0];
                int weight = edge[1];

                if (visited[next]) continue;

                // 누적 가중치를 큐에 저장
                queue.offer(new int[]{next, cost + weight});
            }
        }

        // 도달할 수 없는 경우
        return -1;
    }
}