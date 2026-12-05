
import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );

        StringTokenizer st = new StringTokenizer(br.readLine());

        int V = Integer.parseInt(st.nextToken());
        int E = Integer.parseInt(st.nextToken());

        int K = Integer.parseInt(br.readLine());

        List<int[]>[] graph = new ArrayList[V + 1];

        for (int i = 1; i <= V; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int i = 0; i < E; i++) {
            st = new StringTokenizer(br.readLine());

            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            int w = Integer.parseInt(st.nextToken());

            graph[u].add(new int[]{v, w});
        }

        int[] dist = new int[V + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);

        PriorityQueue<int[]> queue = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[1], b[1])
        );

        dist[K] = 0;
        queue.offer(new int[]{K, 0});

        while (!queue.isEmpty()) {

            int[] current = queue.poll();

            int now = current[0];
            int cost = current[1];

            if (cost > dist[now]) continue;

            for (int[] next : graph[now]) {

                int nextVertex = next[0];
                int newCost = cost + next[1];

                if (newCost < dist[nextVertex]) {

                    dist[nextVertex] = newCost;

                    queue.offer(new int[]{nextVertex, newCost});
                }
            }
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 1; i <= V; i++) {
            sb.append(
                dist[i] == Integer.MAX_VALUE ? "INF" : dist[i]
            ).append('\n');
        }

        System.out.print(sb);
    }
}
